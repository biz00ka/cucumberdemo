package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.example.factory.DriverManager;
import org.example.utils.ConfigUtils;

public class IonAppHooks {

    @Before()
    public void setup() {
        System.out.println("Inside before hook.");
        ConfigUtils configUtils = ConfigUtils.getConfig("config.properties");

        DriverManager.setDriver(configUtils.getKeyValue("browser"));
        //System.out.println("Driver values set is " + DriverManager.getDriver());
    }

    @After()
    public void tearDown() {
        if (DriverManager.getDriver() != null) {
            DriverManager.getDriver().quit();
            DriverManager.removeDriver();
        }
    }

}
