package org.example.pages;


import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DataPortalPage extends CommonPagesActions{

    private WebDriver driver;
    public DataPortalPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//h2[text()='Data sets']")
    private WebElement dataPortal;


    public void verifyDataPortalPage()
    {
        Assertions.assertTrue(verifyElement(dataPortal).isDisplayed(),"Data portal text is not present");
    }
}
