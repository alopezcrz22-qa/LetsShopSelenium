package allanacademy.pageobjects;

import allanacademy.AbtractsComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//<============VALIDAR MENSAJE Thankyou for the order============>
public class ConfirmationPagePOM extends AbstractComponents {

    WebDriver driver;

    public ConfirmationPagePOM(WebDriver driver) {
        super(driver);
        this.driver = driver;
        //Initializate pageFactory
        PageFactory.initElements(driver, this);

    }

    //---------Locators login -PageFactory
    //-----Elementos que contiene la pagina web de confirmacion de compra

    //String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
    //  Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
    @FindBy(css = ".hero-primary")
    WebElement confirmMessage;

    //Metodo para validar el mensaje de confirmacion de compra
    //Tipo String ya que retorna un mensaje de confirmacion que se muestra en la pagina
    public String confirmMessagePage(){
        //String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
        //retorna el mensaje de confirmacion que se muestra en la pagina
        return confirmMessage.getText();
    }

    //Elementos instanciados en la clase abstracta
    // driver.findElement(By.cssSelector("li:nth-child(5) button:nth-child(1)")).click();
    // driver.close();

}
