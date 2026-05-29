package TestRandom;

import allanacademy.pageobjects.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class RegisterLogin {

    WebDriver driver= new ChromeDriver();

    //Creamos un arreglo de los productos que vamos a seleccionar
    String[] productNames = {"ADIDAS ORIGINAL", "ZARA COAT 3"};
    //y lo convertimos en una lista
    List<String> itemsNeededList = Arrays.asList(productNames);

    @BeforeMethod(alwaysRun=true)
    public void setUp()
    {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://rahulshettyacademy.com/client");
    }

    @Test
    public void registerautomation()
    {

        RegistrerAutomationPOM registrerAutomationPOM=new RegistrerAutomationPOM(driver);
        registrerAutomationPOM.setBtnRegister();
        registrerAutomationPOM.fillRegistrationForm("Angel", "López",
                "angel6@example.com", "9876543210", "Password123!",
                "Password123!");
        String validateRegistration = registrerAutomationPOM.validateRegistrationSuccess();
        Assert.assertTrue(validateRegistration.equalsIgnoreCase("Account Created Successfully"));

        String validateAccount = registrerAutomationPOM.validateAccountCreatedMessage();
        Assert.assertTrue(validateAccount.equalsIgnoreCase("Account Created Successfully"));
    }

    //Tenemos que agregar waitElementAppear para los elmentos login
    @Test()
    public void LoginPage()
    {
        //Inicializamos objeto LoginPOM
        LoginPOM loginPOM = new LoginPOM(driver);
        loginPOM.goTo();
        //Metodo login --> que recibe email,password
        loginPOM.loginShop("angel6@example.com", "Password123!");
    }

    @Test
    public void submitOrder() throws InterruptedException { //El Interrupted Exception es para el metodo sleep que se usa en el metodo filterProducts de la clase GetProductsPOM, para esperar a que se cargue la pagina y evitar errores de elementos no encontrados
        //----------Aqui se agregara el codigo del producto, carrito, checkout, etc

        //Inicializamos objeto getProductsPOM
        GetProductsPOM getProductsPOM= new GetProductsPOM(driver);
        //Invocamos el metodo(accion) y lo guardamos en la lista WebElement
        List<WebElement> products = getProductsPOM.getProductList();
        //Enviamos el valor de la lista itemsNeededList al metodo filterProducts para que filtre los productos y los agregue al carrito
        getProductsPOM.filterProducts(itemsNeededList);
        //Este metodo goToCart, pertence a la clase reutilizable AbstractC
        //pero como getProducts POM extiende de la clase lo podemos instanciar asi y usarlo
        getProductsPOM.goToCart();


        //----------Aqui se agregara el codigo de validar el producto, etc
        // Inicializamos el objeto CartPagePOM
        CartPagePOM cartPagePOM = new CartPagePOM(driver);
        //------------Invocamos el metodo validar si el producto se encuentra en la pagina "Mi carrito"
        //enviamos los valores itemsNeededList y guardamos el resultado en una variable tipo boolean
        Boolean match = cartPagePOM.validateProduct(itemsNeededList);
        //Validamos
        Assert.assertTrue(match);
        //damos click al boton "CHECKOUT"
        cartPagePOM.goToCheckout();

        //Aqui se agregara el codigo de "Checkout"
        CheckoutPagePOM checkoutPagePOM = new CheckoutPagePOM(driver);
        checkoutPagePOM.completeCheckout("4152 9031 9292 2293", "122", "Angel", "india");
        checkoutPagePOM.goToConfirmatioPage();

        //Aqui se agrega codigo de "Confirmation"
        ConfirmationPagePOM confirmationPagePOM= new ConfirmationPagePOM(driver);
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
