package Tests;

import TestComponents.BaseTest;
import allanacademy.pageobjects.CartPagePOM;
import allanacademy.pageobjects.CheckoutPagePOM;
import org.jspecify.annotations.NonNull;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class JsonFiles extends BaseTest {

    //========Clase agregar productos desde JSON FILES
    @Test(dataProvider = "getDataJson")
    //dependsOnMethod ->significa que depende del test de arriba para poder ejecutarsese
    //dataProvider ->Significa que va a usar un proveedor de datos para ejecutar el test, en este caso el metodo getData que se encuentra abajo del test
    public void useJsonData(@NonNull HashMap<String,Object> input) throws InterruptedException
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
        getProductsPOM = loginPOM.loginShop((String) input.get("email"), (String) input.get("password")); //-> de esta manera se manda a obtener los datos en el HashMap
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

    @DataProvider //Proveedor de data tipo Json
    //Creamos un metodo de tipo Object(String,Object) llamado getDataJson
    public Object[][] getDataJson() throws IOException {
        //Creamos un objeto tipo HashMap-> de tipo lista hashmap ya que asi se encuentran los datos en el JSON
        String jsonPath  =
                System.getProperty("user.dir") + "//src//test//java//data//letsShop.json";
        //Ubicacion de nuestro archivo json en el proyecto
        //->De esta manera creamos un objeto que reciba String,Int,Boolean,List

        // Crear un ArrayList de HashMap que recibe valor string y lo convierte a object
        // para almacenar los datos del JSON
        //por eso es importante castear al usarlo
        ArrayList<HashMap<String,Object>> data = getJsonDataToMap(jsonPath);

        //retorna como object los index de los objetos dependiendo de los elementos del json
        // Primera iteración: {{data.get(0)}} → primer usuario y producto
        // Segunda iteración: {{data.get(1)}} → segundo usuario y producto
        return new Object[][] {{data.get(0)} ,{data.get(1)}};

    }
}

