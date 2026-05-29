package allanacademy.pageobjects;

import allanacademy.AbtractsComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

//<============Completar nuestra compra en la pagina checkout ============>
public class CheckoutPagePOM extends AbstractComponents {

    WebDriver driver;

    public CheckoutPagePOM(WebDriver driver) {

        super(driver);
        //initialization driver local
        this.driver = driver;
        //Initializate pageFactory
        PageFactory.initElements(driver, this);

    }
    //-----Locators login -PageFactory
    //-----Elementos que contiene la pagina web

    //Primero borramos la tarjeta de credito que esta
    //driver.findElement(By.xpath("//input[@value='4542 9931 9292 2293']")).clear();
    @FindBy(xpath = "//input[@value='4542 9931 9292 2293']")
    WebElement deleteCard;

    //Agragamos la tarjeta de credito
    //a.sendKeys(driver.findElement(By.cssSelector("input[class$='input txt text-validated']:nth-child(2)"))
    @FindBy(css = "input[class$='input txt text-validated']:nth-child(2)")
    WebElement addCard;

    //Seleccinamos CVV (//div[@class='field small'])[2]//input
    //  a.sendKeys(driver.findElement(By.xpath("(//div[@class='field small'])[2]//input")), "123")
    @FindBy(xpath = "(//div[@class='field small'])[2]//input")
    WebElement boxCvv;

    //Seleccionamos Nombre de la tarjeta
    //driver.findElement(By.xpath("(//div[@class='field']//input)[2]")).sendKeys("Angel");
    @FindBy(xpath = "(//div[@class='field']//input)[2]")
    WebElement boxNameCard;

    //Ahora la accion sera encontrar el chekbox select country y enviar el texto "INDIA"
    //a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india")
    @FindBy(css = "[placeholder='Select Country']")
    WebElement boxCountry;

    //Entoncxes CLIC EN LA OPCION 2 -> "INDIA"
    //driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
    @FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
    WebElement selectCountry;

    //Entoncxes CLIC EN EL BOTON -> "PLACE ORDER"
    //driver.findElement(By.cssSelector(".action__submit")).click();
    @FindBy(css = ".action__submit")
    WebElement btnPlaceOrder;


    //----Elementos que pertenecen a un elemento ->ex: elemento que se encuentra dentro de
    // cada producto, por lo que no se puede usar @FindBy

    //Espera hasta que el elemento de la "caja" donde vienen los resultados de "INDIA" apararezcan
    //  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
    By waitCountry = By.cssSelector(".ta-results");


    //------Actions -PageFactory

    //Metodo para completar la compra en la pagina checkout, con los datos que se le envien por dataprovider
    public void completeCheckout(String cardNumber, String cvv, String nameCard, String countryName) {

        //primero borramos la tarjeta de credito que esta
        deleteCard.clear();

        //Creamos la iteraccion java AJAX
        Actions a = new Actions(driver);

        //Agragamos la tarjeta de credito
        //a.sendKeys(driver.findElement(By.cssSelector("input[class$='input txt text-validated']:nth-child(2)")), "4152 9031 9292 2293")
        //          .build().perform(); //TERMINAMOS LA ACCION AJAX
        a.sendKeys(addCard, cardNumber)
                .build().perform();

        //Seleccionamos el mes de expiracion
        //Metodo de seleccionar un elemento Dropdown-Static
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
        //  a.sendKeys(driver.findElement(By.xpath("(//div[@class='field small'])[2]//input")), "123")
               // .build().perform(); //TERMINAMOS LA ACCION AJAX
        a.sendKeys(boxCvv, cvv)
                .build().perform();

        //Seleccionamos Nombre de la tarjeta
        //driver.findElement(By.xpath("(//div[@class='field']//input)[2]")).sendKeys("Angel");
        boxNameCard.sendKeys(nameCard);

        //Ahora la accion sera encontrar el chekbox select country y enviar el texto "INDIA"
        //a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india")
        // .build().perform(); //TERMINAMOS LA ACCION AJAX
        a.sendKeys(boxCountry, countryName)
                .build().perform(); //TERMINAMOS LA ACCION AJAX


        //Espera hasta que el elemento de la "caja" donde vienen los resultados de "INDIA" apararezcan
        //  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
        waitForElementToAppear(waitCountry);

        //Entoncxes CLIC EN LA OPCION 2 -> "INDIA"
        //driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
        selectCountry.click();


    }

    //Metodo para   ir a la pagina de confirmacion, despues de completar el checkout
    //Es tipo ConfirmationPagePOM ya que despues de dar click al boton "Place Order" nos redirigira
    // a la pagina de Confirmacion y queremos usar sus metodos
    public ConfirmationPagePOM goToConfirmatioPage(){
        //Entoncxes CLIC EN EL BOTON -> "PLACE ORDER"
        //driver.findElement(By.cssSelector(".action__submit")).click();
        btnPlaceOrder.click();
        // Sigue el patrón Page Object: después de una acción que produce navegación
        // es conveniente devolver el Page Object de la página destino para seguir interactuando
        // con ella de forma tipada y encapsulada.
        return new ConfirmationPagePOM(driver);
    }

}
