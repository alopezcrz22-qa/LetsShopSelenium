package allanacademy.pageobjects;

import allanacademy.AbtractsComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

//<============Inicia sesion============>
public class LoginPOM extends AbstractComponents {
    //Variable driver de tipo webdriver
    WebDriver driver;

    // Constructor del driver
    public LoginPOM(WebDriver driver){
        super(driver);
        //initialization driver local
        this.driver=driver;
        //Initializate pageFactory
        PageFactory.initElements(driver, this);

    }

    //----Locators login -PageFactory

    //driver.findElement(By.id("userEmail")).sendKeys("aalanlz210m@gmail.com");
    @FindBy(id="userEmail")
    WebElement userEmail;

    //driver.findElement(By.id("userPassword")).sendKeys("@reS1823");
    @FindBy(id="userPassword")
    WebElement userPassword;

    //driver.findElement(By.id("login")).click();
    @FindBy(id="login")
    WebElement login;

    //----Elementos que pertenecen al producto----->> No se pueden usar @FindBy
    //O es un elemento en el cual vamos a usarlo para el metodo waitForAppear
    // Ejemplo:

    // Esperar a que el formulario sea visible
    // wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));
    //By boxemail = By.id("userEmail");

    //-------Actions -PageFactory

                    //Metodo login --> que recibe email,password
                    //Es tipo GetProductsPOM ya que despues de hacer login nos redirigira
                    // a la pagina de productos y queremos usar sus metodos
                    public GetProductsPOM loginShop(String email, String password)
                    {
                        //Localizador que enviara el parametro email creado del metodo
                        userEmail.sendKeys(email);
                        //Localizador que enviara el parametro password creado del metodo
                        userPassword.sendKeys(password);
                        //Localizador que enviar un click
                        login.click();

                        // Sigue el patrón Page Object: después de una acción que produce navegación
                        // es conveniente devolver el Page Object de la página destino para seguir interactuando
                        // con ella de forma tipada y encapsulada.
                        return new GetProductsPOM(driver);
                    }

                    //Metodo de Ir a la pagina web 1
                    //Podemos usar en AbstractComponent, pero como es un metodo que solo se usara en esta clase lo dejamos aqui
                    public void goTo()
                    {
                        driver.get("https://rahulshettyacademy.com/client");
                        //Se crea metodo en abs components para evitar repetir este codigo en cada clase,
                        //pero lo dejo aqui para mostrar que se puede usar aqui tambien
                        //driver.manage().window().maximize();
                        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                    }


                    //Metodo de Ir a la pagina web
                    //Sin usar el BaseTest
                    public void goTo1()
                    {
                        driver.get("https://rahulshettyacademy.com/client");
                        driver.manage().window().maximize();
                        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                    }


//==========================0bten el mensaje de error
    //Localizador -> POM
    //driver.findElement(By.cssSelector("[class*='flyInOut']")).getText();
    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;

    //Accion espera que se muestre el mensaje
    // y retornalo
    public String getErrorMessage()
    {
        waitForWebElementToAppear(errorMessage);
        return errorMessage.getText();
    }
}
