package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class SauceLoginPage extends CommonPagesActions{

    private WebDriver driver;

    public SauceLoginPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy (id = "user-name")
    private WebElement userName;

    @FindBy (id = "password")
    private WebElement password;

    @FindBy (id = "login-button")
    private WebElement loginButton;

    @FindBy (xpath = "//span[@class='title']")
    private WebElement productLabel;

    public void getSauceDemo(String url)
    {
        driver.get(url);
    }

    public void enterUserName(String userName)
    {
        fillTextBox(this.userName,userName);
    }

    public void enterPassword(String pass)
    {
        fillTextBox(this.password,pass);
    }

    public void clickLoginButton()
    {
        clickOnElement(loginButton);
    }

    public void validateHomePage()
    {
        Assert.assertTrue(productLabel.isDisplayed(),"Product label is not visible");
    }

}
