package allanacademy.pageobjects;

import allanacademy.AbtractsComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

//<============Obten y guarda todos los productos============>
//<============Clickea el producto============>

//Clase que extiende de componentes reutilzables AbstractComponents
public class GetProductsPOM extends AbstractComponents {

    WebDriver driver;

    //Constructor
    public GetProductsPOM(WebDriver driver) {
        //varible super
        super(driver);
        //initialization driver local
        this.driver = driver;
        //Initializate pageFactory
        PageFactory.initElements(driver, this);

    }

    //----------Locators GetProducts -PageFactory

    //Obten por medio de la clase padre (div) todos los productos de la pagina
    //List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
    @FindBy(css = ".mb-3")
    List<WebElement> products;

    //----Elementos que pertenecen al producto o un elemento en especifico----->> No se pueden usar @FindBy
    //O es un elemento en el cual vamos a usarlo para el metodo waitForAppear

    //Dentro del producto, encuentra el botón "Add to Cart" y haz clic para agregarlo al carrito.
    //product.findElement(By.cssSelector(".card-body button:last-of-type")).click();
    //Se agrega de la siguente manera ya que es un elemento que se encuentra dentro de
    //cada producto, por lo que no se puede usar @FindBy
    By btnAddToCart = By.cssSelector(".card-body button:last-of-type");

    //Espera a que desaparezca el toast container "Login Succesful" antes de continuar
    //wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#toast-container")));
    By loginsucces = By.cssSelector("#toast-container");

    //Espera explicita parq que cargen todos los productos de la pagina
    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
    By productsBy = By.xpath("//div[contains(@class,'mb-3')]");

    //Espera a que aparezca el mensaje de confirmación producto agregado (toast))
    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
    By toastmessg = By.cssSelector("#toast-container");

    //Espera a que desaparezca el loader/animación antes de continuar
    //wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
    @FindBy(css = ".ng-animating")
    WebElement loader;


    //--------Actions -PageFactory

    //<============Obtener todos los productos de la pagina web============>
    //Es tipo Lista porque queremos obtener todos los productos de la pagina
    // y guardarlos en una lista para luego filtrarlos
    public List<WebElement> getProductList() {
        //Espera a que desaparezca el mensaje de confirmación "Login Successful" antes de continuar
        waitForElementToAppear(loginsucces);
        //Espera explicita para que cargen todos los productos de la pagina
        waitForElementToAppear(productsBy);
        //de la lista<WebElement> y return los products
        return products;
    }

    //<============Agrega mis productos seleccionados al carrito============>
    //Recibira la lista itemsNeededList de tipo List<String> declarada en DataProvider o BasedeDatos/Excel
    //La cual contiene los nombres de los productos que queremos agregar al carrito
    public void filterProducts(List<String> itemsNeededList) throws InterruptedException {

        // Usamos un bucle tradicional para evitar "Stale Elements"
        // Cada vez que hacemos clic, el DOM cambia, así que re-obtenemos los productos
        for (String itemNeeded : itemsNeededList) {
            // Re-obtener la lista de productos cada vez para evitar stale elements
            //List<WebElement> currentProducts = driver.findElements(By.cssSelector(".mb-3"));

            // Buscar un producto que coincide con el nombre de los productos obtenidos de la pagina web
            for (WebElement product : getProductList()){
            //for (WebElement product : currentProducts) {
                //Si llegaramos a obtener los elementos directamente por el nombre y no por la clase padre(div)
                //habra que borrar este codigo
                //Busca por nombre del producto dentro de cada producto, ya que el nombre se encuentra dentro de un elemento <b> por lo que se usa el cssSelector "b"
                String name = product.findElement(By.cssSelector("b")).getText();

                if (name.contains(itemNeeded)) {
                    // Acción: Dentro del producto, encuentra el botón "Add to Cart" y haz clic para agregarlo al carrito.
                    //product.findElement(By.cssSelector(".card-body button:last-of-type")).click();
                    product.findElement(btnAddToCart).click();
                    // Espera a que aparezca el mensaje de confirmación (toast)
                    waitForElementToAppear(toastmessg);

                    // Espera a que desaparezca el loader/animación antes de continuar
                    waitForElementToDisappear(loader);

                    // Una vez clickeado, salimos del ciclo interno para ir al siguiente producto
                    break;
                }
            }
        }
    }

}


