package TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

//Clase para reintentar los test que fallan , se puede configurar el numero de intentos
public class Retryes implements IRetryAnalyzer {

    //En este caso al menos 1 vez si el test falla , se reintentara y si vuelve a fallar no se reintentara mas
    int count = 0;
    int maxTry = 1;

    @Override
    public boolean retry(ITestResult result) {
        if(count<maxTry)
        {
            count++;
            return true;
        }
        return false;
    }
}
