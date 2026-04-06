package org.example.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public final class DriverFactory {



    public static WebDriver setupDriver(String browser)
    {
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "chrome" :
                driver= new ChromeDriver();
                break;
            case "firefox" :
                driver= new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Incorrect browser name provided.");


        }
        return driver;

    }

}
