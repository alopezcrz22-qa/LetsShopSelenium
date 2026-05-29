package allanacademy.AbtractsComponents;

import allanacademy.pageobjects.CartPagePOM;
import allanacademy.pageobjects.LoginPOM;
import allanacademy.pageobjects.OrderPagePOM;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//<============Clase abstracta-> elementos reutilizables============>>
public class AbstractComponents {
    //Variable driver de tipo webdriver
    WebDriver driver;

    //Constructor del driver
    public AbstractComponents(WebDriver driver) {
        //Inicializamos driver
        this.driver = driver;
        //Inicializamos anotacion pagefactory @FindBy
        PageFactory.initElements(driver, this);

    }

    //-------Locators->POM

    //-----------------Click a el boton -> "Ir al Carrito"------
    //agregamos en la clase reutilizables ya que este btn se encuentra en el header de la pagina
    //driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
    @FindBy(css = "[routerlink*='cart']")
    WebElement btnCart;

    //Click al boton de SignOut
    // driver.findElement(By.cssSelector("li:nth-child(5) button:nth-child(1)")).click();
    @FindBy(css = "li:nth-child(5) button:nth-child(1)")
    WebElement btnSignOut;

    //Click al boton  "Ir ala pagina de ordenes"
    //driver.findElement(By.cssSelector("[routerlink*='myorders']")).click();
    @FindBy(css = "[routerlink*='myorders']")
    WebElement orderHeader;

    //<============Elementos reutilizables============>>

    //-------Actions->POM

    //Header "Ir al Carrito"
    //Instancia de la clase CartPagePOM para poder usar sus metodos
    public CartPagePOM goToCart()
    {
        btnCart.click();

        //Porque despues de dar click al header reedirigiremos a cartPage
        //instanciamos  la clase cartPagePOM para poder usar sus metodos
        //return la instancia de la clase cartPagePOM para poder usar sus metodos en el test
        //Usar metodo POM
        return new CartPagePOM(driver);
    }

    //Header "Ir a la pagina de Ordenes"
    public OrderPagePOM goToOrdersPage()
    {
        orderHeader.click();
        //Porque despues de dar click al header reedirigiremos a OrderPagePOM
        //instanciamos  la clase OrderPagePOM para poder usar sus metodos
        //return la instancia de la clase OrderPagePOM para poder usar sus metodos en el test
        //Usar metodo POM

        return new OrderPagePOM(driver);
    }

    //Header "SignOut"
    public void signOut()
    {
        waitForWebElementToAppear(btnSignOut);
        //Click al boton de SignOut
        // driver.findElement(By.cssSelector("li:nth-child(5) button:nth-child(1)")).click();
        btnSignOut.click();
        //new LoginPOM(driver);

    }

    //Metodo hacer scrollWindow
    public void scrollWindowsTab(){
        //Inicializamos el metodo javascript para poder hacer scroll down
        JavascriptExecutor js =(JavascriptExecutor)driver;
        //Ahora js executamos el script que hara scroll a la abajo 500
        js.executeScript("window.scrollBy(0,500)");
    }

   /* //Metodo staticDropdown
    public Select staticDropdown(WebElement ele)
    {
        //Seleccionamos el mes de expiracion
        //StaticDrpdown -Creamos un dato tipo WebElement, en donde por id es el static dropdown
        WebElement monthexp = driver.findElement((By) ele);
        //Se crea un objeto, siempre se usara para el dropdown
        Select dropdownM = new Select(monthexp);
        //Que accion y que elemento vamos a elegir en este caso por index(position)
        return dropdownM;
    }
    */


    //Metodo waitForElementToAppear(By findBy)
    //By toastmessg = By.cssSelector("#toast-container");
    public void waitForElementToAppear(By findBy) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    //Wait Util waitForWebElementToAppear
    //@FindBy(css = "[routerlink*='cart']")
    //WebElement btnCart;
    public void waitForWebElementToAppear(WebElement findBy) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(findBy));

    }

    //Metodo waitForElementToDisappear(WebElement ele)
    //@FindBy(css = "[routerlink*='cart']")
    //WebElement btnCart;
    public void waitForElementToDisappear(WebElement ele) throws InterruptedException {
      Thread.sleep(1000);
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
	//wait.until(ExpectedConditions.invisibilityOf(ele));
    }
}
