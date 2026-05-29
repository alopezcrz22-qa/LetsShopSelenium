package TestRandom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterAutomation2 {

    WebDriver driver= new ChromeDriver();

    /*@BeforeMethod(alwaysRun=true)
    public void setUp()
    {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://rahulshettyacademy.com/client");
    }

    @Test
    public void registerautomation()
    {

        RegistrerAutomationPOM registrerAutomationPOM=new RegistrerAutomationPOM(driver);
        registrerAutomationPOM.setBtnRegister();
        registrerAutomationPOM.fillRegistrationForm("Angel", "López",
                "angel60@example.com", "9876543210", "Password123!",
                "Password123!");
        String validateRegistration = registrerAutomationPOM.validateRegistrationSuccess();
        Assert.assertTrue(validateRegistration.equalsIgnoreCase("Account Created Successfully"));

        String validateAccount = registrerAutomationPOM.validateAccountCreatedMessage();
        Assert.assertTrue(validateAccount.equalsIgnoreCase("Account Created Successfully"));

        registrerAutomationPOM.goToLoginPage();
    }*/
}
