package TestRandom;

import TestComponents.BaseTest;
import TestComponents.Retryes;
import allanacademy.pageobjects.CartPagePOM;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class errorValidations extends BaseTest {

    //Pertence al grupo ErrorHandling y si el test falla , se reintentara 1 vez
    @Test(groups = {"ErrorHandling"},retryAnalyzer=Retryes.class)
    public void LoginErrorValidation() throws IOException, InterruptedException {
        //Inicializamos objeto y incializamos letsShop de BaseTest
        //LoginPOM loginPOM = letsShop();
        //Metodo login --> que recibe email,password

        loginPOM.loginShop("anshika@gmail.com", "Iamki000");
        Assert.assertEquals(loginPOM.getErrorMessage(), "Incorrect eil or password.");
    }

    @Test()
    public void ProductErrorValidation() throws IOException, InterruptedException
    {
        //Inicializamos objeto y incializamos letsShop de BaseTest
        //LoginPOM loginPOM = letsShop();
        //Creamos un arreglo de los productos que vamos a seleccionar
        String[] productNames = {"ADIDAS ORIGINAL", "ZARA COAT 3"};
        //y lo convertimos en una lista
        List<String> itemsNeededList = Arrays.asList(productNames);

        getProductsPOM = loginPOM.loginShop("aalanlz210m@gmail.com", "@reS1823");;

        //Invocamos  el metodo getProductList para obtener la lista de productos que se muestran en la pagina
        //y lo guardamos en la lista WebElement
        //Lo agregue en comentarios ya que siento que no hay un uso aqui si no en pageobjects ya guardo los productos
        //List<WebElement> products = getProductsPOM.getProductList();
        //Enviamos el valor de la lista itemsNeededList al metodo filterProducts para que filtre los productos y los agregue al carrito
        getProductsPOM.filterProducts(itemsNeededList);


        //BOTON "Ir al carrito"

        //Este metodo goToCart, pertence a la clase reutilizable AbstractC
        //ya que al ser un elemento del header este puede ir ahi
        //pero como getProducts POM extiende de la clase lo podemos instanciar asi y usarlo
        //getProductsPOM.goToCart();
        //===============================================00
        //Por metodo POM
        //Primero creamos el objeto y lo instanciamos con el metodo goToCart,
        // Sigue el patrón Page Object: después de una acción que produce navegación
        // es conveniente devolver el Page Object de la página destino para seguir interactuando
        // con ella de forma tipada y encapsulada.
        CartPagePOM cartPagePOM = getProductsPOM.goToCart();

        //<============En la seccion Carrito Validar si agregamos al carrito los productos del arreglo============>
        // Inicializamos el objeto CartPagePOM
        //CartPagePOM cartPagePOM = new CartPagePOM(driver);


        //Invocamos el metodo validar si el producto se encuentra en la pagina "Mi carrito"
        //enviamos los valores itemsNeededList y guardamos el resultado en una variable tipo boolean
        Boolean match = cartPagePOM.validateProduct(itemsNeededList);
        //Validamos
        Assert.assertFalse(match);

    }


}
