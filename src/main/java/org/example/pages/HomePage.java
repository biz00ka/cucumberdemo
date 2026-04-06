package org.example.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class HomePage extends CommonPagesActions{

    private WebDriver driver;

    public HomePage(WebDriver driver)
    {
        super(driver);
        this.driver= driver;
        PageFactory.initElements(driver,this);
    }

   @FindBy (xpath="(//li[@id='menu-item-70351']/a[text()=' Analytics '])[2]")
   private WebElement analyticsHeader;


    @FindBy(xpath = "//ul[@class='sub-menu']//li[@id='menu-item-70368']/a")
    private WebElement dataPortal;

    @FindBy(xpath="//button[text()='Accept All']")
    private WebElement acceptCookieButton;

    @FindBy(xpath ="//button[text()='Reject All']")
    private WebElement rejectCookieButton;

    public void goToHomePageUrl(String url)
    {
        driver.get(url);
    }

    public void acceptCookieButton()
    {
        clickOnElement(acceptCookieButton);
    }

    public void rejectCookieButton()
    {
        clickOnElement(rejectCookieButton);
    }

    public void verifyAnalyticsHeader()
    {
        Assertions.assertTrue(verifyElement(analyticsHeader).isDisplayed(),"Element not present.");

    }

    public DataPortalPage moveToDataPortal()
    {
        hoverAndCLickOnElement(analyticsHeader,dataPortal);
        return new DataPortalPage(driver);
    }


}
