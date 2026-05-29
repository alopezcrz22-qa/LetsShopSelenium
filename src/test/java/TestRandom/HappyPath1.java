package TestRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class HappyPath1 {
    public static void main(String[] args){


        //Creamos un arreglo de los productos que vamos a seleccionar
        String[] productNames = {"ADIDAS ORIGINAL", "ZARA COAT 3"};
        //String[] productNames = {"ADIDAS ORIGINAL"};
        //y lo convertimos en una lista
        List<String> itemsNeededList = Arrays.asList(productNames);

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");

        //<============Inicia sesion============>
        driver.findElement(By.id("userEmail")).sendKeys("aalanlz210m@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("@reS1823");
        driver.findElement(By.id("login")).click();




        //<============Obten y guarda todos los productos============>

        //Creamos el metodo para la espera explicita
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        //Espera a que desaparezca el toast container "Login Succesful" antes de continuar
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#toast-container")));
        //Usa el metodo para esperar a que cargen todos los productos de la pagina
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class*='mb-3']")));
        //Obten por medio de la clase padre (div) todos los productos de la pagina
        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));


        //<============Filtra y clickea a los productos del arreglo============>
        //stream() -> Convierte la lista products (de tipo List<WebElement>) en un stream para procesarla funcionalmente.
        products.stream()
                //filter(product -> { ... })
                //Filtra los productos según una condición:
                .filter(product -> {
                    //Extrae el nombre del producto del elemento HTML (etiqueta <b>)
                    String name = product.findElement(By.cssSelector("b")).getText();
                    //Devuelve true solo si ese nombre está en itemsNeededList
                    //Descarta false los productos que no coinciden
                    //Resultado: Solo quedan los productos deseados (ej: "ADIDAS ORIGINAL", "ZARA COAT 3")
                    return itemsNeededList.contains(name);
                })
                //forEach(product -> { ... })
                //Para cada producto filtrado, ejecuta estas acciones y puedas dar pasar todos los prodcutos:
                .forEach(product -> {

                    //Acción: Dentro del producto, encuentra el botón "Add to Cart" y haz clic para agregarlo al carrito.
                    product.findElement(By.cssSelector(".card-body button:last-of-type")).click();

                    //Espera a que aparezca el mensaje de confirmación (toast)
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

                    //Espera a que desaparezca el loader/animación antes de continuar
                    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
                });

        //-----------------Click a el boton -> "Ir al Carrito"------
        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

        //<============En la seccion Carrito Validar si agregamos al carrito los productos del arreglo============>

        //En el carrito se mostrara todos los productos agregados
        //Obten por medio de la clase padre (div) todos los productos de la pagina
        //PARENT TO CHILD - Desde el elemento QUE CONTIENE EL NOMBRE DEL PRODUCTO(Seccion y Nombre)
        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
        //Ahora creando una variable tipo boolean donde cualquier match entre todos los elementos
        // validamos que el nombre del pruducto se encuentren en el carrito
        Boolean match = cartProducts.stream()
                .anyMatch(cartProduct -> itemsNeededList.stream()
                    .anyMatch(item -> item.equalsIgnoreCase(cartProduct.getText())));
        Assert.assertTrue(match);

        //-----------------Click a el boton -> "CHECKOUT"---------------

        //Inicializamos el metodo javascript para poder hacer scroll down
        JavascriptExecutor js =(JavascriptExecutor)driver;
        //Ahora js executamos el script que hara scroll a la abajo 500
        js.executeScript("window.scrollBy(0,500)");
        //Espera hasta que el boton apararezca
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@class='totalRow']/button")));

       //damos click al boton
        driver.findElement(By.cssSelector(".totalRow button")).click();

        //<============Completar nuestra compra en la pagina checkout ============>
        //Creamos la iteraccion java AJAX
        Actions a = new Actions(driver);

        //primero borramos la tarjeta de credito que esta
        driver.findElement(By.xpath("//input[@value='4542 9931 9292 2293']")).clear();

        //Agragamos la tarjeta de credito
        a.sendKeys(driver.findElement(By.cssSelector("input[class$='input txt text-validated']:nth-child(2)")), "4152 9031 9292 2293")
                .build().perform(); //TERMINAMOS LA ACCION AJAX

        //Seleccionamos el mes de expiracion
        //StaticDrpdown -Creamos un dato tipo WebElement, en donde por id es el static dropdown
        WebElement monthexp = driver.findElement(By.cssSelector(".input.ddl:first-of-type"));
        //Se crea un objeto, siempre se usara para el dropdown
        Select dropdownM = new Select(monthexp);
        //Que accion y que elemento vamos a elegir en este caso por index(position)
        dropdownM.selectByIndex(7);

        //Seleccionamos el año de expiracion
        WebElement yearExp = driver.findElement(By.cssSelector(".input.ddl:last-of-type"));
        //Se crea un objeto, siempre se usara para el dropdown
        Select dropdownY = new Select(yearExp);
        //Que accion y que elemento vamos a elegir en este caso por index(position)
        dropdownY.selectByIndex(26);

        //Seleccinamos CVV (//div[@class='field small'])[2]//input
        a.sendKeys(driver.findElement(By.xpath("(//div[@class='field small'])[2]//input")), "123")
                .build().perform(); //TERMINAMOS LA ACCION AJAX

        //Seleccionamos Nombre de la tarjeta
                driver.findElement(By.xpath("(//div[@class='field']//input)[2]")).sendKeys("Angel");
        //a.sendKeys(driver.findElement(By.xpath("(//div[@class='field']//input)[2]")), "Angel Alan")
          //      .build().perform(); //TERMINAMOS LA ACCION AJAX

        //Ahora la accion sera encontrar el chekbox select country y enviar el texto "INDIA"
        a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india")
                .build().perform(); //TERMINAMOS LA ACCION AJAX
        //Espera hasta que el elemento de la "caja" donde vienen los resultados de "INDIA" apararezcan
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

        //Entoncxes CLIC EN LA OPCION 2 -> "INDIA"
        driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
        //Entoncxes CLIC EN EL BOTON -> "PLACE ORDER"
        driver.findElement(By.cssSelector(".action__submit")).click();

        //<============VALIDAR MENSAJE Thankyou for the order============>
        String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

        driver.findElement(By.cssSelector("li:nth-child(5) button:nth-child(1)")).click();
       // driver.close();


    }
}
