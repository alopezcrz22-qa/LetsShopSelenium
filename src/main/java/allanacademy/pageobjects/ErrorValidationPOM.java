package allanacademy.pageobjects;

import allanacademy.AbtractsComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ErrorValidationPOM extends AbstractComponents {
    //Variable driver de tipo webdriver
    WebDriver driver;

    // Constructor del driver
    public ErrorValidationPOM(WebDriver driver){
        super(driver);
        //initialization driver local
        this.driver=driver;
        //Initializate pageFactory
        PageFactory.initElements(driver, this);

    }

    //Localizador -> POM
    //driver.findElement(By.cssSelector("[class*='flyInOut']")).getText();
    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;

    //Accion espera que se muestre el mensaje
    // y retornalo
    public String getErrorMessage()
    {
        waitForWebElementToAppear(errorMessage);
        return errorMessage.getText();
    }
}
