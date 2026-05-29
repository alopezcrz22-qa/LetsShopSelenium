package allanacademy.pageobjects;

import allanacademy.AbtractsComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderPagePOM extends AbstractComponents {
    WebDriver driver;

    //Constructor con la varible super driver uso en clase que usaran el extends
    //los constructores siempre deben llevar el nombre de la clase
    public OrderPagePOM(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    //Btn Ir a la pagina "Verificar mis compras"
    @FindBy(css = ".totalRow button")
    WebElement checkoutEle;

    //Obten la lista de elementos de la pagina "Verificar mis compras"
    //En este caso la lista viene en manera de tablas y asi lo localizamos
    @FindBy(css = "tr td:nth-child(3)")
    private List<WebElement> productNames;


    //Metodo valida si mi compra de mi producto fue exitosa
    //te enviare un productName tipo String
    public Boolean VerifyOrderDisplay(String productName) {
        Boolean match = productNames.stream()
                .anyMatch(product -> product.getText()
                        .equalsIgnoreCase(productName));
        return match;

    }
}
