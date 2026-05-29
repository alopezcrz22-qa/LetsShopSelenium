package allanacademy.pageobjects;

import allanacademy.AbtractsComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

//<============En la seccion Carrito Validar si agregamos al carrito los productos del arreglo============>

public class CartPagePOM  extends AbstractComponents {
    WebDriver driver;

    //Constructor
    public CartPagePOM(WebDriver driver) {
        //varible super
        super(driver);
        //initialization driver local
        this.driver = driver;
        //Initializate pageFactory
        PageFactory.initElements(driver, this);
    }


    //------Locators GetProducts -PageFactory

    //Obten por medio de la clase padre (div) todos los productos de la pagina
    //PARENT TO CHILD - Desde el elemento QUE CONTIENE EL NOMBRE DEL PRODUCTO(Seccion y Nombre)
    //List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
    @FindBy (css = ".cartSection h3")
    List<WebElement> cartProducts;

    //-----------------Click a el boton -> "CHECKOUT"---------------
    //driver.findElement(By.cssSelector(".totalRow button")).click();
    @FindBy (css = ".totalRow button")
    WebElement bntCheckout;

    //Espera hasta que el boton "CHECKOUT" apararezca
    // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@class='totalRow']/button")));
    By btnCheckoutV  = By.cssSelector(".totalRow button");


    //-------Actions ---
    //Ahora creamops el metodo que retornara un valor boolean y recibira nuestros productos del arreglo
    // para validar si se encuentran en la pagina "Mi carrito"
    public Boolean validateProduct(List<String> itemsNeededList){
        Boolean match = cartProducts.stream()
                .anyMatch(cartProduct -> itemsNeededList.stream()
                        .anyMatch(item -> item.equalsIgnoreCase(cartProduct.getText())));
        //regresa match si encuentra el producto en la pagina "Mi carrito"
        return match;
    }

    //  Metodo para dar click a Btn "Comprar los productos de mi carrito"
    //Es tipo CheckoutPagePOM ya que despues de dar click al boton nos redirigira
    // a la pagina CheckoutPage y queremos usar sus metodos
    public CheckoutPagePOM goToCheckout(){

        //Inicializamos el metodo javascript para poder hacer scroll down ya que al inicio no se encuentra el boton
        scrollWindowsTab();
        //Esperamos a que el boton "Checkout" aparezca
        waitForElementToAppear(btnCheckoutV);
        //Click al boton "Checkout"
        bntCheckout.click();
        //instanciamos  la clase CheckoutPagePOM para poder usar sus metodos
        //return la instancia de la clase CheckoutPagePOM para poder usar sus metodos en el test
        //Usar metodo POM
        return new CheckoutPagePOM(driver);
    }
}
