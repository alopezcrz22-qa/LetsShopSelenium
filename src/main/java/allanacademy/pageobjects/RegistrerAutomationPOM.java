package allanacademy.pageobjects;

import allanacademy.AbtractsComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

//<============VALIDAR MENSAJE Thankyou for the order============>
public class RegistrerAutomationPOM extends AbstractComponents {

    WebDriver driver;

    public RegistrerAutomationPOM(WebDriver driver) {
        super(driver);
        this.driver = driver;
        //Initializate pageFactory
        PageFactory.initElements(driver, this);

    }

    //Locators login -PageFactory
    //-----Elementos que contiene la pagina web de confirmacion de compra

    //Clik boton "Register"
    @FindBy(css = ".btn1")
    WebElement btnRegister;

    //driver.findElement(By.id("firstName")).sendKeys("Maria");
    @FindBy(id = "firstName")
    WebElement txtFirstName;

    //driver.findElement(By.id("lastName")).sendKeys("Antonia");
    @FindBy(id = "lastName")
    WebElement txtLastName;

    //driver.findElement(By.id("userEmail")).sendKeys("mari@example.com");
    @FindBy(id = "userEmail")
    WebElement txtEmail;

    //driver.findElement(By.id("userMobile")).sendKeys("1234567890");
    @FindBy(id = "userMobile")
    WebElement txtMobile;

    // ============ SELECCIONAR GÉNERO ============
    //driver.findElement(By.xpath("//input[@value='Male'][@formcontrolname='gender']")).click();
    @FindBy(xpath = "//input[@value='Male'][@formcontrolname='gender']")
    WebElement radioMale;

    // ============ RELLENAR CONTRASEÑAS ============
    //driver.findElement(By.id("userPassword")).sendKeys("Password123!");
    @FindBy(id = "userPassword")
    WebElement txtPassword;

    //driver.findElement(By.id("confirmPassword")).sendKeys("Password123!");
    @FindBy(id = "confirmPassword")
    WebElement txtConfirmPassword;

    // ============ ACEPTAR TÉRMINOS ============
    //driver.findElement(By.xpath("//input[@formcontrolname='required']")).click();
    @FindBy(xpath = "//input[@formcontrolname='required']")
    WebElement checkTerms;

    // ============ ENVIAR FORMULARIO ============
    //driver.findElement(By.id("login")).click();
    @FindBy(id = "login")
    WebElement btnSubmit;

    // ============ ESPERAR CONFIRMACIÓN ============
    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
    //String waitMessage =  driver.findElement(By.cssSelector("#toast-container .toast-message")).getText();
    @FindBy(css = "#toast-container")
    WebElement txtWaitMessage;
    //Assert.assertTrue(waitMessage.contains("Registration Successful"), "El mensaje de confirmación no es correcto");


    // ============ Valida mensaje cuenta creada ============
    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Account Created Successfully']")));
    //String confirmMessage =  driver.findElement(By.xpath("//h1[text()='Account Created Successfully']")).getText();
    @FindBy(xpath = "//h1[text()='Account Created Successfully']")
    WebElement txtConfirmMessage;
    //Assert.assertTrue(confirmMessage.equalsIgnoreCase("Account Created Successfully"));

    //driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
    @FindBy(xpath = "//button[@class='btn btn-primary']")
    WebElement btnGoToLogin;


    //----Elementos que pertenecen al elemeneto ->ex: elemento que se encuentra dentro de
    // cada producto, por lo que no se puede usar @FindBy

    // Esperar a que el formulario sea visible
    // wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));
    By boxFirstName = By.id("firstName");

    // ============ ESPERAR CONFIRMACIÓN ============
    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
    By toastMessagecontainer = By.cssSelector("#toast-container");

    // ============ Valida mensaje cuenta creada ============
    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Account Created Successfully']")));
    By accountMessageCreated = By.xpath("//h1[text()='Account Created Successfully']");

    //-------------Acciones Page Object Model


    public void setBtnRegister() {
        btnRegister.click();
    }

    public void fillRegistrationForm(String firstName, String lastName, String email, String mobile, String password, String confirmPassword) {


        // Esperar a que el formulario sea visible
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));
        waitForElementToAppear(boxFirstName);

        // ============ RELLENAR CAMPOS DE TEXTO ============
        //driver.findElement(By.id("firstName")).sendKeys("Maria");
        txtFirstName.sendKeys(firstName);
        //driver.findElement(By.id("lastName")).sendKeys("Antonia");
        txtLastName.sendKeys(lastName);
        //driver.findElement(By.id("userEmail")).sendKeys("mari@example.com");
        txtEmail.sendKeys(email);
        //driver.findElement(By.id("userMobile")).sendKeys("1234567890");
        txtMobile.sendKeys(mobile);

        // ============ SELECCIONAR OCUPACIÓN ============
        WebElement selectOcc = driver.findElement(By.cssSelector("select[formcontrolname$='occupation']"));
        //Se crea un objeto, siempre se usara para el dropdown
        Select dropdownM = new Select(selectOcc);
        //Que accion y que elemento vamos a elegir en este caso por index(position)
        dropdownM.selectByIndex(3);

        // ============ SELECCIONAR GÉNERO ============
        //driver.findElement(By.xpath("//input[@value='Male'][@formcontrolname='gender']")).click();
        radioMale.click();


        // ============ RELLENAR CONTRASEÑAS ============
        //driver.findElement(By.id("userPassword")).sendKeys("Password123!");
        txtPassword.sendKeys(password);
        //driver.findElement(By.id("confirmPassword")).sendKeys("Password123!");
        txtConfirmPassword.sendKeys(confirmPassword);

        // ============ ACEPTAR TÉRMINOS ============
        //driver.findElement(By.xpath("//input[@formcontrolname='required']")).click();
        checkTerms.click();

        // ============ ENVIAR FORMULARIO ============
        //driver.findElement(By.id("login")).click();
        btnSubmit.click();

    }

    public String validateRegistrationSuccess() {
        // ============ ESPERAR CONFIRMACIÓN ============
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
        waitForElementToAppear(toastMessagecontainer);
        //String waitMessage =  driver.findElement(By.cssSelector("#toast-container .toast-message")).getText();
        return txtWaitMessage.getText();
        //Assert.assertTrue(waitMessage.contains("Registration Successful"), "El mensaje de confirmación no es correcto");
    }

    public String validateAccountCreatedMessage() {

        // ============ Valida mensaje cuenta creada ============
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Account Created Successfully']")));
        waitForElementToAppear(accountMessageCreated);
        //String confirmMessage =  driver.findElement(By.xpath("//h1[text()='Account Created Successfully']")).getText();
        return txtConfirmMessage.getText();
        //Assert.assertTrue(confirmMessage.equalsIgnoreCase("Account Created Successfully"));

    }

    public LoginPOM goToLoginPage() {
        //driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
        btnGoToLogin.click();
        //return    new LoginPOM(driver);
        //Instanciamos  la clase LoginPOM para poder usar sus metodos
        //return la instancia de la clase LoginPOM para poder usar sus metodos en el test
        return new LoginPOM(driver);

    }
}

