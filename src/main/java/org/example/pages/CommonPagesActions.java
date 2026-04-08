package org.example.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonPagesActions {

    private WebDriver driver;

    private WebDriverWait wait;

    public CommonPagesActions(WebDriver driver)
    {
        //System.out.println("driver is "+driver);
        this.driver=driver;
        this.wait= new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickOnElement(By by)
    {
        WebElement element= wait.until(ExpectedConditions.elementToBeClickable(by));
        element.click();
    }
    public void clickOnElement(WebElement element)
    {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    public void hoverOnElement(By by)
    {
        Actions actions= new Actions(driver);
        WebElement element=wait.until(ExpectedConditions.elementToBeClickable(by));
        actions.moveToElement(element)
                .pause(Duration.ofSeconds(2))
                .perform();

    }

    public void hoverAndCLickOnElement(WebElement hoverBy, WebElement clickBy)
    {
        Actions actions= new Actions(driver);
        actions.moveToElement(hoverBy)
                .pause(Duration.ofSeconds(2))
                .click(clickBy)
                .build()
                .perform();
    }

    public WebElement verifyElement(By by)
    {
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    public WebElement verifyElement(WebElement element)
    {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void fillTextBox(WebElement element, String value)
    {
        wait.until(ExpectedConditions.elementToBeClickable(element)).sendKeys(value);
    }

    public void acceptAlert()
    {
        Alert alert= driver.switchTo().alert();
        alert.accept();
    }

    public void dismissAlert()
    {
        Alert alert= driver.switchTo().alert();
        alert.dismiss();
    }

}
