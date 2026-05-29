package TestRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class RegisterAutomation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //Nota: Agregar pagina principal y dar click a crear cuenta
        driver.get("https://rahulshettyacademy.com/client/#/auth/register");

        //try {
            // Esperar a que el formulario sea visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));

            // ============ RELLENAR CAMPOS DE TEXTO ============
            driver.findElement(By.id("firstName")).sendKeys("Maria");
            driver.findElement(By.id("lastName")).sendKeys("Antonia");
            driver.findElement(By.id("userEmail")).sendKeys("mari@example.com");
            driver.findElement(By.id("userMobile")).sendKeys("1234567890");

            // ============ SELECCIONAR OCUPACIÓN ============
             WebElement selectOcc = driver.findElement(By.cssSelector("select[formcontrolname$='occupation']"));
            //Se crea un objeto, siempre se usara para el dropdown
            Select dropdownM = new Select(selectOcc);
            //Que accion y que elemento vamos a elegir en este caso por index(position)
            dropdownM.selectByIndex(3);

            // ============ SELECCIONAR GÉNERO ============
            driver.findElement(By.xpath("//input[@value='Male'][@formcontrolname='gender']")).click();

            // ============ RELLENAR CONTRASEÑAS ============
            driver.findElement(By.id("userPassword")).sendKeys("Password123!");
            driver.findElement(By.id("confirmPassword")).sendKeys("Password123!");

            // ============ ACEPTAR TÉRMINOS ============
            driver.findElement(By.xpath("//input[@formcontrolname='required']")).click();

            // ============ ENVIAR FORMULARIO ============
            driver.findElement(By.id("login")).click();

            // ============ ESPERAR CONFIRMACIÓN ============
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
            String waitMessage =  driver.findElement(By.cssSelector("#toast-container .toast-message")).getText();
            Assert.assertTrue(waitMessage.contains("Registration Successful"), "El mensaje de confirmación no es correcto");


            // ============ Valida mensaje cuenta creada ============
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Account Created Successfully']")));
            String confirmMessage =  driver.findElement(By.xpath("//h1[text()='Account Created Successfully']")).getText();
            Assert.assertTrue(confirmMessage.equalsIgnoreCase("Account Created Successfully"));

            //
            driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();

        //} catch (Exception e) {
          //  System.out.println("Error durante el registro: " + e.getMessage());
            //e.printStackTrace();
        //} finally {
          //  driver.quit();
        }
    }


