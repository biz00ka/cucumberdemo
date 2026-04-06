package org.example.factory;

import org.openqa.selenium.WebDriver;

public class DriverManager {

    // creating a threadlocal webdriver object

    private static ThreadLocal<WebDriver> driverLocal= new ThreadLocal<>();

    public static WebDriver getDriver()
    {
        return driverLocal.get();
    }

    public static void setDriver(String browser)
    {
        driverLocal.set(DriverFactory.setupDriver(browser));
    }

    public static void removeDriver()
    {
        driverLocal.remove();
    }
}
