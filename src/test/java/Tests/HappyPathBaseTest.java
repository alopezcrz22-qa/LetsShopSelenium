package Tests;

import TestComponents.BaseTest;
import allanacademy.pageobjects.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

//Extiende de la clase BaseTest para heredar la inicializacion del driver ,el metodo de login
//y La inicialización del objetos de las clases
public class HappyPathBaseTest extends BaseTest {

    //Inicializamos objeto getProductsPOM ->Ya Inicializado en "Base Test"
    //ya que sera un objeto que usaremos en varios test
    //GetProductsPOM getProductsPOM= new GetProductsPOM(driver);
    //GetProductsPOM getProductsPOM;

    //Metodo ya se encuentra en BaseTest al abrir navegador
    //WebDriver driver= new ChromeDriver();

    //Creamos un arreglo de los productos que vamos a seleccionar
    String[] productNames = {"ADIDAS ORIGINAL", "ZARA COAT 3"};
    //y lo convertimos en una lista
    List<String> itemsNeededList = Arrays.asList(productNames);


    //                          ============LOGIN==============
    //Se ejecuta antes de cada metodo de test, es decir antes de cada test se ejecutara el metodo LoginPage para hacer login y asi poder usar los metodos de la pagina de productos
    @BeforeMethod(alwaysRun = true)
    public void LoginPage() throws IOException {
        //Inicializamos objeto LoginPOM
        //LoginPOM loginPOM = new LoginPOM(driver); -> asi es como se crea sin usar encapsulamiento POM

        //Inicializamos objeto y incializamos letsShop de BaseTest
        //Ya no es necesario ya que en BaseTest el @BeforeClass inicializa el driver, abre el navegador
        // y el metodo goTo()
        // LoginPOM loginPOM = letsShop(); ->Asi es como se inicializa el metodo letsShop() sin usar encapsulamiento POM
        // y usar sus metodos sin tener que crear un objeto de la clase LoginPOM

        //Metodo de Ir a la pagina web -> Ya se encuentra en BaseTest letsShop();
        //loginPOM.goTo();

        //Metodo login --> que recibe email,password
        //loginPOM.loginShop("aalanlz210m@gmail.com", "@reS1823"); -> asi es como se crea sin usar encapsulamiento POM

        //Metodo POM
        //Que es lo que voy a abrir despues de hacer login con mis credenciales(objeto) -> getProducts();
        //por eso instanciamos getProductsPOM
        //Que objeto hijo y metodo voy hacer justo antes de getProducts(); -> loginPOM.loginShop

        //No se crea el objeto completo ya que en Base test se inicizalizo el objeto hijo
        // GetProductsPOM getProdutsPOM ya con solo con inicializar su hijo en minusculas del objeto
        getProductsPOM = loginPOM.loginShop("aalanlz210m@gmail.com", "@reS1823");
    }


    //===========Select Producto → Ir al Carrito y validar → Completar Checkout → Confirmación de compra
    @Test
    public void submitOrder() throws InterruptedException { //El Interrupted Exception es para el metodo sleep que se usa en el metodo filterProducts de la clase GetProductsPOM, para esperar a que se cargue la pagina y evitar errores de elementos no encontrados

        //Test principal: flujo completo de compra (login → producto → carrito → checkout → confirmación)

        //Inicializamos objeto getProductsPOM
        //GetProductsPOM getProductsPOM= new GetProductsPOM(driver); -> asi es como se crea sin usar encapsulamiento POM

        //En el proyecto original este se encuentra de esta manera
        //pero al yo dividir las acciones Login, productos, carrito, checkout y confirmacion en diferentes Test
        //Por eso el metodo ya se encuentra en @BeforeMethod Login
        //GetProductsPOM getProductsPOM= loginPOM.loginShop("aalanlz210m@gmail.com", "@reS1823");

        //<============Obtener todos los productos de la pagina web============>
        //Lo agregue en comentarios ya que siento que no hay un uso aqui, si no en pageobjects ya guardo los productos
        //Guardamos en la lista <WebElement>
        //e invocamos el objeto hijo y el metodo getProductList para obtener la lista de productos que se muestran en la pagina
        //List<WebElement> products = getProductsPOM.getProductList();


        //<============Agrega mis productos seleccionados ============>
        //Inicializamos objeto hijo de la clase GetProductsPOM();
        //Al metodo filterProducts enviamos el valor de la lista itemsNeededList
        //para que filtre los productos y los agregue al carrito
        getProductsPOM.filterProducts(itemsNeededList);

        //<============CLICK al BOTON "Ir al carrito" ============>

        // Metodo POM
        //¿Que es lo que voy a abrir despues de dar click al boton?
        // R= voy ir a la pagina "CARTOPAGE"-> CartPagePOM();
        //1.-Inicializamos la clase y creamos el objeto
        //¿Que objeto hijo y accion voy hacer justo antes de ir a CartPagePOM();?
        //R= Darle click al boton "Ir al carrito" -> getProductsPOM.goToCart();
        //2.-Inicializamos la clase e iniciamos la accion -> getProductsPOM.goToCart();

        //==============================================
        //Este metodo goToCart, pertence a la clase reutilizable AbstractC
        //Si lo buscamos este metodo no se encuentra en la clase getProductsPOM
        //porque que al ser un elemento del header este puede ir ahi y si llegaramos a querer volver ir a mi caarito
        //desde otra clase ex-> ConfirmaCompra ya no tendremos que crear la misma acción nuevamente
        //Entonces como getProductsPOM extiende de la clase Abstracta lo podemos instanciar asi y usarlo
        //getProductsPOM.goToCart(); -> asi es como se crea sin usar encapsulamiento POM

        CartPagePOM cartPagePOM = getProductsPOM.goToCart();

        //<============En la seccion Carrito Validar si agregamos al carrito los productos del arreglo============>
        // Inicializamos el objeto CartPagePOM
        //CartPagePOM cartPagePOM = new CartPagePOM(driver); -> asi es como se crea sin usar encapsulamiento POM


        //Guardamos el resultado en una variable tipo booleana
        //Objeto ya inicializado arriba -> CartPagePOM cartPagePOM = getProductsPOM.goToCart();
        //y invocamos el metodo validar si el producto se encuentra en la pagina "Mi carrito"
        //enviamos los valores itemsNeededList
        Boolean match = cartPagePOM.validateProduct(itemsNeededList);
        //Validamos
        Assert.assertTrue(match);

        //<============CLICK al BOTON "CHECKOUT" ============>

        //Invocamos el metodo DEL BOTON
        //cartPagePOM.goToCheckout(); -> asi es como se crea sin usar encapsulamiento POM

        // Metodo POM
        //¿Que es lo que voy a abrir despues de dar click al boton?
        // R= voy ir a la pagina "CHECKOUT"-> CheckoutPagePOM();
        //1.-Inicializamos la clase y creamos el objeto -> CheckoutPagePOM checkoutPagePOM
        //¿Que objeto hijo y accion voy hacer justo antes de ir a CheckoutPagePOM();?
        //R= Darle click al boton "CHECKOUT" -> cartPagePOM.goToCheckout();
        //2.-Inicializamos la clase e iniciamos la accion -> cartPagePOM.goToCheckout();
        CheckoutPagePOM checkoutPagePOM = cartPagePOM.goToCheckout();

        //<============Completar nuestra compra en la pagina checkout ============>
        // Inicializamos el objeto CartPagePOM
        //CheckoutPagePOM checkoutPagePOM = new CheckoutPagePOM(driver); -> asi es como se crea sin usar encapsulamiento POM

        //Invocamos el metodo de completar los datos de la pagina
        checkoutPagePOM.completeCheckout("4152 9031 9292 2293", "122", "Angel", "india");


        //Invocamos el metodo DEL BOTON "Confirmation page"
        //checkoutPagePOM.goToConfirmatioPage(); -> asi es como se crea sin usar encapsulamiento POM

        // Metodo POM
        //¿Que es lo que voy a abrir despues de dar click al boton?
        // R= voy ir a la pagina "Confirmation page"-> ConfirmationPagePOM;
        //1.-Inicializamos la clase y creamos el objeto -> ConfirmationPagePOM confirmationPagePOM
        //¿Que objeto hijo y accion voy hacer justo antes de ir a ConfirmationPagePOM();?
        //R= Darle click al boton "Confirmation page" -> checkoutPagePOM.goToConfirmatioPage();
        //2.-Inicializamos la clase e iniciamos la accion -> checkoutPagePOM.goToConfirmatioPage();

        ConfirmationPagePOM confirmationPagePOM = checkoutPagePOM.goToConfirmatioPage();

        //<============VALIDAR MENSAJE Thankyou for the order============>
        // Inicializamos el objeto ConfirmationPagePOM
        //ConfirmationPagePOM confirmationPagePOM= new ConfirmationPagePOM(driver); -> asi es como se crea sin usar encapsulamiento POM

        //Guarda en un string  el mensaje de confirmación que se muestra en la pagina
        //Inicializamos el objeto hijo confirmationPagePOM y invoca el metodo
        String confirmMessage = confirmationPagePOM.confirmMessagePage();
        //Valida que el mensaje de confirmación sea igual a "THANKYOU FOR THE ORDER."
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

        //Cierra sesión
        //Inicializamos el objeto hijo confirmationPagePOM y invoca el metodo
        confirmationPagePOM.signOut();

    }

    @Test //dependsOnMethod ->significa que depende del test de arriba para poder ejecutarse
    public void OrderHistoryTest()
    {
        // Login  - Reutilizamos el metodo de login del @BeforeMethod para hacer login
        loginPOM.loginShop("aalanlz210m@gmail.com", "@reS1823");

        // Navegar a la página de órdenes (hereda de AbstractComponent)
        //Clase anterior getProdcustPOM
        //Metodo goToOrdersPage, pertence a la clase reutilizable AbstractC
        //Si lo buscamos este metodo no se encuentra en la clase getProductsPOM
        //porque que al ser un elemento del header este puede ir ahi y si llegaramos a querer volver
        // ir a mi pagina de ordenes desde otra clase ex-> ConfirmaCompra ya no tendremos
        OrderPagePOM ordersPage = loginPOM.goToOrdersPage();

        // Verificar que el producto aparece en el historial de compras
        Assert.assertTrue(ordersPage.VerifyOrderDisplay("ZARA COAT 3"),
                "El producto no se encuentra en el historial de órdenes");
    }

  /*Ya agregado en Base Test
  @AfterMethod(alwaysRun=true)
    public void tearDown()
    {
        driver.quit();
    }
   */
}
