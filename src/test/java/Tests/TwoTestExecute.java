package Tests;

import TestComponents.BaseTest;
import allanacademy.pageobjects.CartPagePOM;
import allanacademy.pageobjects.CheckoutPagePOM;
import allanacademy.pageobjects.ConfirmationPagePOM;
import allanacademy.pageobjects.OrderPagePOM;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

//Extiende de la clase BaseTest para heredar la inicializacion del driver ,el metodo de login
//y La inicialización del objetos de las clases
public class TwoTestExecute extends BaseTest {

    //Inicializamos objeto getProductsPOM ->Ya Inicializado en "Base Test"
    //ya que sera un objeto que usaremos en varios test
    //GetProductsPOM getProductsPOM= new GetProductsPOM(driver);
    //GetProductsPOM getProductsPOM;

    //Metodo ya se encuentra en BaseTest al abrir navegador
    //WebDriver driver= new ChromeDriver();

    //Creamos un arreglo de los productos que vamos a seleccionar
    //Ya se encuentra en DataProvider
    //String[] productNames = {"ADIDAS ORIGINAL", "ZARA COAT 3"};
    //y lo convertimos en una lista
    //List<String> itemsNeededList = Arrays.asList(productNames);

    //separamos cada test por Historia de usuario
    //es decir al ir a transferenecias primero debemos
    // 1-iniciar el navegador ,2-Iniciar sesion 3.Ir a transferencias
    // 1.-Iniciar el navegador y 2.-Iniciar sesion se repite en cada historia de usuario, por lo que se hace una clase BaseTest para heredar esos pasos a cada test y no repetir codigo

    //                          ============LOGIN=============


    //===========Select Producto → Ir al Carrito y validar → Completar Checkout → Confirmación de compra
    @Test(dataProvider = "getDataHashMap",groups = {"Purchase"})
    //DataProvider
    public void submitOrder(HashMap<String,Object> input) //-> Asi se agrega para poder recibir HashMap en nuestro test
            throws InterruptedException { //El Interrupted Exception es para el metodo sleep que se usa en el metodo filterProducts de la clase GetProductsPOM, para esperar a que se cargue la pagina y evitar errores de elementos no encontrados


        //Test principal: flujo completo de compra (login → producto → carrito → checkout → confirmación)
        //Inicializamos objeto LoginPOM
        //LoginPOM loginPOM = new LoginPOM(driver); -> asi es como se crea sin usar encapsulamiento POM

        //Inicializamos objeto y incializamos letsShop de BaseTest
        //Ya no es necesario ya que en BaseTest el @BeforeClass inicializa el driver, abre el navegador
        // y el metodo goTo()
        // LoginPOM loginPOM = letsShop(); ->Asi es como se inicializa el metodo letsShop() sin usar encapsulamiento POM
        // y usar sus metodos sin tener que crear un objeto de la clase LoginPOM

        //Metodo de Ir a la pagina web -> Ya se encuentra en BaseTest letsShop();
        //loginPOM.goTo();

        //--------------------------------------

        //Metodo login --> que recibe email,password
        //loginPOM.loginShop("aalanlz210m@gmail.com", "@reS1823"); -> asi es como se crea sin usar encapsulamiento POM

        //Metodo POM
        //Que es lo que voy a abrir despues de hacer login con mis credenciales(objeto) -> getProducts();
        //por eso instanciamos getProductsPOM
        //Que objeto hijo y metodo voy hacer justo antes de getProducts(); -> loginPOM.loginShop

        //No se crea el objeto completo ya que en Base test se inicizalizo el objeto hijo
        // GetProductsPOM getProdutsPOM ya con solo con inicializar su hijo en minusculas del objeto
        getProductsPOM = loginPOM.loginShop((String)input.get("email"), (String)input.get("password")); //-> de esta manera se manda a obtener los datos en el HashMap
        //->Es importante castear el dato que vamos a enviar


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
        List<WebElement> products = getProductsPOM.getProductList();


        //<============Agrega mis productos seleccionados ============>
        //Inicializamos objeto hijo de la clase GetProductsPOM();
        //Al metodo filterProducts enviamos el valor de la lista itemsNeededList
        //para que filtre los productos y los agregue al carrito
                //List<String> itemsNeededList = (List<String>) input.get("itemsNeededList");
                getProductsPOM.filterProducts((List<String>) input.get("itemsNeededList")); //->Es importante castear el dato que vamos a enviar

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
        Boolean match = cartPagePOM.validateProduct((List<String>) input.get("itemsNeededList")); //->Es importante castear el dato que vamos a enviar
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

    //========Clase Revisar si en mi orden de compras se encuentra el producto selecionado
    @Test(dependsOnMethods = {"submitOrder"}, dataProvider = "getDataObject")
    //dependsOnMethod ->significa que depende del test de arriba para poder ejecutarsese
    //dataProvider ->Significa que va a usar un proveedor de datos para ejecutar el test, en este caso el metodo getData que se encuentra abajo del test
    public void OrderHistoryTest(String email, String password, String productName)
    //Que tipo de datos y los valores vamos a recibir
    //deben de ser el mismo nombre que el de la clase LoginPOM
    {
        // Login  - Reutilizamos el metodo de login del @BeforeMethod para hacer login
        //y enviamos los valores de data provider
        loginPOM.loginShop(email, password);

        // Navegar a la página de órdenes (hereda de AbstractComponent)
        //Clase anterior getProdcustPOM
        //Metodo goToOrdersPage, pertence a la clase reutilizable AbstractC
        //Si lo buscamos este metodo no se encuentra en la clase getProductsPOM
        //porque que al ser un elemento del header este puede ir ahi y si llegaramos a querer volver
        // ir a mi pagina de ordenes desde otra clase ex-> ConfirmaCompra ya no tendremos
        OrderPagePOM ordersPage = loginPOM.goToOrdersPage();

        // Verificar que el producto aparece en el historial de compras
        Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName),
                "El producto no se encuentra en el historial de órdenes");
    }


    /*
    //========Clase agregar productos desde JSON FILES
    @Test(dataProvider = "getDataJson")
    //dependsOnMethod ->significa que depende del test de arriba para poder ejecutarsese
    //dataProvider ->Significa que va a usar un proveedor de datos para ejecutar el test, en este caso el metodo getData que se encuentra abajo del test
    public void useJsonData(@NonNull HashMap <String,Object> input) throws InterruptedException
    //Que tipo de datos y los valores vamos a recibir
    //deben de ser el mismo nombre que el de la clase LoginPOM
    {
        //Test principal: flujo completo de compra (login → producto → carrito → checkout → confirmación)
        //Inicializamos objeto LoginPOM
        //LoginPOM loginPOM = new LoginPOM(driver); -> asi es como se crea sin usar encapsulamiento POM

        //Inicializamos objeto y incializamos letsShop de BaseTest
        //Ya no es necesario ya que en BaseTest el @BeforeClass inicializa el driver, abre el navegador
        // y el metodo goTo()
        // LoginPOM loginPOM = letsShop(); ->Asi es como se inicializa el metodo letsShop() sin usar encapsulamiento POM
        // y usar sus metodos sin tener que crear un objeto de la clase LoginPOM

        //Metodo de Ir a la pagina web -> Ya se encuentra en BaseTest letsShop();
        //loginPOM.goTo();

        //--------------------------------------

        //Metodo login --> que recibe email,password
        //loginPOM.loginShop("aalanlz210m@gmail.com", "@reS1823"); -> asi es como se crea sin usar encapsulamiento POM

        //Metodo POM
        //Que es lo que voy a abrir despues de hacer login con mis credenciales(objeto) -> getProducts();
        //por eso instanciamos getProductsPOM
        //Que objeto hijo y metodo voy hacer justo antes de getProducts(); -> loginPOM.loginShop

        //No se crea el objeto completo ya que en Base test se inicizalizo el objeto hijo
        // GetProductsPOM getProdutsPOM ya con solo con inicializar su hijo en minusculas del objeto
        getProductsPOM = loginPOM.loginShop((String)input.get("email"), (String)input.get("password")); //-> de esta manera se manda a obtener los datos en el HashMap
        //->Es importante castear el dato que vamos a enviar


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
        //List<String> itemsNeededList = (List<String>) input.get("itemsNeededList");
        getProductsPOM.filterProducts((List<String>) input.get("itemsNeededList")); //->Es importante castear el dato que vamos a enviar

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
        Boolean match = cartPagePOM.validateProduct((List<String>) input.get("itemsNeededList")); //->Es importante castear el dato que vamos a enviar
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

    }

     */



    //========Cuando agregamos dos objetos entonces en el test se ejecutaran las veces
    // que hayamos agregado objetos en el data provider, en este caso se ejecutara dos veces el test OrderHistoryTest

    @DataProvider //Proveedor de data tipo Object
    //Creamos un metodo de tipo Object(String,Int) llamado getData
    public Object[][] getDataObject()
    {
        //y retornalo
        //La informacion que vamos a enviar es el email y password para hacer login
        return new Object[][] {
                {"aalanlz210m@gmail.com", "@reS1823","ZARA COAT 3"}
        };
    }


    @DataProvider //Proveedor de data tipo HashMap
    //Creamos un metodo de tipo Object(String,Object) llamado getDataHashMap
    public Object[][] getDataHashMap() {
        //Creamos un objeto tipo HashMap-> de tipo string ya que asi se encuentran los datos en nuestro proyecto
        HashMap<String, Object> map = new HashMap<>(); //->De esta manera creamos un objeto que reciba String,Int,Boolean,List
        map.put("email", "aalanlz210m@gmail.com");
        map.put("password", "@reS1823");
       //map.put("productName", "ZARA COAT 3");
        //Asi se convierte un hashmap en una lista de productos
        map.put("itemsNeededList", Arrays.asList("ADIDAS ORIGINAL", "ZARA COAT 3")); //->Convertimos el arreglo de productos en una lista

        /*/Se pueden crear otro objeto con los mismo paramaetros pero diferentes datos
        HashMap<String, String> map1 = new HashMap<String, String>();
        map1.put("email", "aalanlz210m@gmail.com");
        map1.put("password", "@reS1823");
        map1.put("productName", "ADIDAS ORIGINAL");

         */

        //retorna como object ambos objetos
        return new Object[][] {{map} /*,{map1}*/};

    }


   /* @DataProvider //Proveedor de data tipo Json
    //Creamos un metodo de tipo Object(String,Object) llamado getDataHashMap
    public Object[][] getDataJson() throws IOException {
        //Creamos un objeto tipo HashMap-> de tipo lista hashmap ya que asi se encuentran los datos en el JSON
        String jsonPath  =
                System.getProperty("user.dir") + "//src//test//java//data//letsShop.json";
        //Ubicacion de nuestro archivo json en el proyecto
        //->De esta manera creamos un objeto que reciba String,Int,Boolean,List

        // Convertir JSON a List<HashMap> usando ObjectMapper de Jackson
        ArrayList<HashMap<String,Object>> data = getJsonDataToMap(jsonPath);

        //retorna como object ambos objetos
        return new Object[][] {{data.get(0)} ,{data.get(1)}};

    }
    */
}





  /*Ya agregado en Base Test
  @AfterMethod(alwaysRun=true)
    public void tearDown()
    {
        driver.quit();
    }
   */

