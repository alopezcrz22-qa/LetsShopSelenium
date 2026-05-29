package TestComponents;

import allanacademy.Resources.ExtentReporterNG;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

//Clase Listeners que significa que extiende de la clase BaseTest -> la cual usaremos el metodo getScreenshot
//y cuando el programa falle toma una captura

//testListener-> es una interfaz de TestNG que nos permite escuchar los eventos de nuestros test,
// como cuando un test comienza, pasa, falla, etc., y ejecutar acciones en consecuencia, como generar
// reportes o tomar capturas de pantalla
public class Listeners extends BaseTest implements ITestListener {

    ExtentTest test;
    ExtentReports extent = ExtentReporterNG.getReportObject(); //Creamos la clase ExtentReports que nos ayuda a generar reportes avanzados de nuestros test, con la ayuda de la clase ExtentSparkReporter que nos permite configurar algunos elementos del reporte y guardarlo en una ruta especifica
    ThreadLocal<ExtentTest> extentTest= new ThreadLocal<>();  //ThreadLocal es una clase que nos permite crear variables que son locales a cada hilo de ejecución,

    //Cuando inicia el test
    @Override
    public void onTestStart(ITestResult result) {
        test= extent.createTest(result.getMethod().getMethodName());//crea un nuevo test en el reporte con el nombre del método de prueba actual
        extentTest.set(test); //unique thread id(ErrorValidationTest)->test
    }

    //Cuando el test es exitoso
    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test Passed"); //Registra en el reporte que el test ha pasado, utilizando el objeto ExtentTest asociado al hilo actual
    }

    //Cuando el test falla
    @Override
    public void onTestFailure(ITestResult result) {

        extentTest.get().fail(result.getThrowable()); //Registra en el reporte que el test ha fallado, incluyendo la excepción o error que causó la falla, utilizando el objeto ExtentTest asociado al hilo actual

        // Obtener el driver de la clase de prueba que falló usando reflexión para tomar una captura de pantalla
        try {
            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
                    .get(result.getInstance());

        } catch (Exception e1) {

            e1.printStackTrace();
        }



        // Tomar captura de pantalla y agregarla al reporte
        String filePath = null;
        try {

            filePath = getScreenshot(result.getMethod().getMethodName(),driver);
        } catch (IOException e) {
            e.printStackTrace();
        }
        extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onStart(ITestContext context) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onFinish(ITestContext context) {
        // TODO Auto-generated method stub

    }


}
