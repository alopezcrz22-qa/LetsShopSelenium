package TestComponents;

import allanacademy.pageobjects.GetProductsPOM;
import allanacademy.pageobjects.LoginPOM;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;



//=====Esta el el primero que se va hacer en nuestro TEST
//separamos cada test por Historia de usuario
//es decir al ir a transferenecias primero debemos
// 1-iniciar el navegador ,2-Iniciar sesion 3.Ir a transferencias
// 1.-Iniciar el navegador y 2.-Iniciar sesion se repite en cada historia de usuario, por lo que se hace una clase BaseTest para heredar esos pasos a cada test y no repetir codigo
public class BaseTest {

    //Creamos variable driver y Login Page -> Globales
    //ya que ambas las vamos a heredar a otras clases y tambien usaremos en varios metodos
    public WebDriver driver;
    public LoginPOM loginPOM;
    //Inicializamos objeto getProductsPOM
    //ya que sera un objeto que usaremos en varios test
    //GetProductsPOM getProductsPOM= new GetProductsPOM(driver);
    public GetProductsPOM getProductsPOM;


    //Metodo para abrir el navegador
    public WebDriver initializeDriver() throws IOException {
        //Properties es una clase que nos permite leer archivos de propiedades, como el GlobalData.properties, para obtener configuraciones como el navegador a usar
        Properties prop = new Properties();
        //FileInputStream es una clase que nos permite leer archivos, en este caso el GlobalData.properties, para cargar las configuraciones en el objeto Properties
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
                //Click izquierdo GlogalData.propietes and copy path references
                + "\\src\\main\\java\\allanacademy\\Resources\\GlobalData.properties");
        prop.load(fis);

        //Metodo para poder usar la variable browser como global y usar terminal o Jenkins
        String browserName = System.getProperty("browser") != null ?
                System.getProperty("browser") : prop.getProperty("browser");
        //prop.getProperty("browser");


        //Validar nagedador
        if (browserName.contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            //WebDriverManager.chromedriver().setup();
            //Chrome Headless -> sirve para ejecutar sin mostrar navegador
            if (browserName.contains("headless")) {
                options.addArguments("headless");
            }
            driver = new ChromeDriver(options);
            //full screen in headless
            driver.manage().window().setSize(new Dimension(1440, 900));
            //FireFox
        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
            //Edge
        } else if (browserName.equalsIgnoreCase("edge")) {
            System.setProperty("webdriver.edge.driver", "edge.exe");
            driver = new EdgeDriver();
        }

        //Herramientas globales del proyecto
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;
    }

    //Metodo para convertir json a HashMaps String/List/Integers
    //1.En Mvn Repository copiar en pom.xml -> Jackson Databind
    //2.En Mvn Repository copiar en pom.xml -> Apache Commons IO/Apache Commons Lang
    //or Download and import https://commons.apache.org/proper/commons-io/

    //Creamos una clase tipo ArrayList<HashMap<String, Object>> para poder recibir cualquier tipo de dato del JSON, ya sea String, List o Integer
    //y obtenemos el valor filePath ->ruta del archivo json
    public ArrayList<HashMap<String, Object>> getJsonDataToMap(String filePath) throws IOException {

        //Can read json to string
        String jsonContent = FileUtils.readFileToString(new File(filePath),
                StandardCharsets.UTF_8);

        //Can String to HashMap- Jackson Databind
        ObjectMapper mapper = new ObjectMapper();
        ArrayList<HashMap<String, Object>> data = mapper.readValue(jsonContent, new TypeReference<>()
        {
        });

        //regresa data
        return data;

    }

    //=============Metodo obtener capturas de pantalla -> Caso Obtener capturas de los casos fallidos
    //1.En Mvn Repository copiar en pom.xml -> com.aventstacks
    public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
    {
        TakesScreenshot ts = (TakesScreenshot)driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir")
                + "//reports//" + testCaseName + ".png");
        FileUtils.copyFile(source, file);
        return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";


    }

        //Antes de todo test, se ejecutara este método para inicializar el driver y abrir el
        //navegador, ademas de ir a la pagina web de login, para que cada test que herede de
        //esta clase pueda usarlo y no tener que repetir codigo
        //y se ejecuta antes del method

        @BeforeClass
        //Metodo para poder inicializar el driver y abrir el navegador,
        // ademas de ir a la pagina web de login, para que cada test que herede de esta clase
        // pueda usarlo y no tener que repetir este codigo initializeDriver();
        //en cada test
        public LoginPOM letsShop() throws IOException {
            //Inicializar el driver y abrir el navegador
            driver = initializeDriver();

            //Por el camino del metodo POM -¿que voy hacer despues de abrir el navegador?
            //Se refiere a despues de abrir el navegador -> Iremos a la pagina web goTo
            //1.- Instanciamos el objeto LoginPOM
            loginPOM = new LoginPOM(driver);
            // 2.- Inicializamos el metodo goTo para ir a la pagina de login,
            //y asi cada test que herede de esta clase ya estara en la pagina de login
            loginPOM.goTo();
            //3.- y regresamos el objeto loginPOM para usarlo en los test
            return loginPOM;
        }

        //Metodo para cerrar el navegador despues de cada test y se ejecuta antes del method
        @AfterClass(alwaysRun = true)
        public void tearDown()
        {
            driver.quit();
        }

        //=======METODOS


    }

