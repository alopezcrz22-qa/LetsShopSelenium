package allanacademy.Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

    //Creamos la clase ExtentReports que nos ayuda a generar reportes avanzados de nuestros test,
    // con la ayuda de la clase ExtentSparkReporter que nos permite configurar algunos elementos
    // del reporte y guardarlo en una ruta especifica
    public static ExtentReports getReportObject()
    {

        String path =System.getProperty("user.dir")+"//reports//index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("Web Automation LetsCode Results");
        reporter.config().setDocumentTitle("Test Results");

        ExtentReports extent =new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Alan Lopez");
        return extent;



    }
}
