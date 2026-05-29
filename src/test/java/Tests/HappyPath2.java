package Tests;

import TestComponents.BaseTest;
import allanacademy.pageobjects.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

//Extiende de la clase BaseTest para heredar la inicializacion del driver y el metodo de login
public class HappyPath2 {


    WebDriver driver= new ChromeDriver();
    //Creamos un arreglo de los productos que vamos a seleccionar
    String[] productNames = {"ADIDAS ORIGINAL", "ZARA COAT 3"};
    //y lo convertimos en una lista
    List<String> itemsNeededList = Arrays.asList(productNames);

    @BeforeMethod
    public void LoginPage()
    {
        //Inicializamos objeto LoginPOM
        LoginPOM loginPOM = new LoginPOM(driver);
        //Metodo de Ir a la pagina web
        loginPOM.goTo1();
        //Metodo login --> que recibe email,password
        loginPOM.loginShop("aalanlz210m@gmail.com", "@reS1823");
    }

    //Test principal: flujo completo de compra (login → producto → carrito → checkout → confirmación)
    @Test
    public void submitOrder() throws InterruptedException { //El Interrupted Exception es para el metodo sleep que se usa en el metodo filterProducts de la clase GetProductsPOM, para esperar a que se cargue la pagina y evitar errores de elementos no encontrados

        //Inicializamos objeto getProductsPOM
        GetProductsPOM getProductsPOM= new GetProductsPOM(driver);

        //<============Obten y guarda todos los productos============>
        //<============Clickea el producto============>


        //Invocamos  el metodo getProductList para obtener la lista de productos que se muestran en la pagina
        //y lo guardamos en la lista WebElement
        //Lo agregue en comentarios ya que siento que no hay un uso aqui si no en pageobjects ya guardo los productos
        //List<WebElement> products = getProductsPOM.getProductList();
        //Enviamos el valor de la lista itemsNeededList al metodo filterProducts para que filtre los productos y los agregue al carrito
        getProductsPOM.filterProducts(itemsNeededList);


        //Este metodo goToCart, pertence a la clase reutilizable AbstractC
        //ya que al ser un elemento del header este puede ir ahi
        //pero como getProducts POM extiende de la clase lo podemos instanciar asi y usarlo
        //getProductsPOM.goToCart();


        //Por metodo POM
        //Primero creamos el objeto CartPagePOM y lo instanciamos con el objeto anterior getProductPOM
        // y el metodo goToCart,
        // Sigue el patrón Page Object: después de una acción que produce navegación
        // es conveniente devolver el Page Object de la página destino para seguir interactuando
        // con ella de forma tipada y encapsulada.
        CartPagePOM cartPagePOM = getProductsPOM.goToCart();

        //<============En la seccion Carrito Validar si agregamos al carrito los productos del arreglo============>

        // Inicializamos el objeto CartPagePOM
        //Ya inicializado anteriormente arriba
        //CartPagePOM cartPagePOM = new CartPagePOM(driver);


        //Invocamos el metodo validar si el producto se encuentra en la pagina "Mi carrito"
        //enviamos los valores itemsNeededList y guardamos el resultado en una variable tipo boolean
        Boolean match = cartPagePOM.validateProduct(itemsNeededList);
        //Validamos
        Assert.assertTrue(match);

        //Click al boton "CHECKOUT"
        //cartPagePOM.goToCheckout();

        //Metodo POM
        // para ir a la pagina de checkout, este metodo retorna un objeto de la clase
        // CheckoutPagePOM, por lo que podemos usar sus metodos sin tener que crear un objeto de la
        // clase CheckoutPagePOM

        //Se usa regularmente cuando instanciamos la clase CheckoutPagePOM dentro del metodo goToCheckout,
        // pero como el metodo goToCheckout retorna un objeto de la clase CheckoutPagePOM,
        // podemos instanciarlo directamente con el metodo goToCheckout y usar sus metodos sin tener
        // que crear un objeto de la clase CheckoutPagePOM
        CheckoutPagePOM checkoutPagePOM = cartPagePOM.goToCheckout();

        //<============Completar nuestra compra en la pagina checkout ============>
        //Ya inicializado anteriormente arriba
        //CheckoutPagePOM checkoutPagePOM = new CheckoutPagePOM(driver);

        //Accion completa el formulario de checkout con los datos de la tarjeta, etc
        checkoutPagePOM.completeCheckout("4152 9031 9292 2293", "122", "Angel", "india");

        //Metodo POM damos click al boton "Confirmation page"
        //checkoutPagePOM.goToConfirmatioPage();
        ConfirmationPagePOM confirmationPagePOM = checkoutPagePOM.goToConfirmatioPage();

        //<============VALIDAR MENSAJE Thankyou for the order============>
        //Ya creamos el objeto ConfirmationPage arriba ya que el metodo goToConfirmatioPage
        // retorna un objeto de la clase ConfirmationPagePOM, por lo que podemos usar sus metodos
        // sin tener que crear un objeto de la clase ConfirmationPagePOM
        //ConfirmationPagePOM confirmationPagePOM= new ConfirmationPagePOM(driver);

        //Guarda en un string  el mensaje de confirmación que se muestra en la pagina
        String confirmMessage = confirmationPagePOM.confirmMessagePage();
        //Valida que el mensaje de confirmación sea igual a "THANKYOU FOR THE ORDER."
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
        confirmationPagePOM.signOut();

    }

  /*  @AfterMethod(alwaysRun=true)
    public void tearDown()
    {
        driver.quit();
    }
   */
}
