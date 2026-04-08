package stepdef;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.example.factory.DriverManager;
import org.example.pages.SauceLoginPage;
import org.example.utils.ConfigUtils;

public class SauceDemoLoginSteps {

    SauceLoginPage sauceLoginPage=new SauceLoginPage(DriverManager.getDriver());

    @Given("user is on {string} web application")
    public void user_is_on_web_application(String url) {
        sauceLoginPage.getSauceDemo(ConfigUtils.getConfig("config.properties").getKeyValue(url));
    }
    @And("user enters {string} and {string}")
    public void user_enters_username_and_password(String userName, String password) {
        sauceLoginPage.enterUserName(userName);
        sauceLoginPage.enterPassword(password);
        sauceLoginPage.clickLoginButton();
    }
    @Then("user should redirect to home page")
    public void user_should_redirect_to_home_page() {
        sauceLoginPage.validateHomePage();

    }


}
