package stepdef;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.example.factory.DriverManager;
import org.example.pages.DataPortalPage;
import org.example.pages.HomePage;
import org.example.utils.ConfigUtils;

public class HomepageSteps {


    HomePage homePage= new HomePage(DriverManager.getDriver());
    DataPortalPage dataPortalPage= new DataPortalPage(DriverManager.getDriver());

    @Given("user is on Ion Homepage {string}")
    public void user_is_on_ion_homepage_url(String url) {
        homePage.goToHomePageUrl(ConfigUtils.getConfig("config.properties").getKeyValue(url));
    }
    @Given("user hovers on analytics header")
    public void user_hovers_on_analytics_header() {
        homePage.verifyAnalyticsHeader();

    }
    @Given("user clicks on {string} link")
    public void user_clicks_on_link(String link) {
        homePage.moveToDataPortal();
    }
    @Then("user is redirected to data portal page")
    public void user_is_redirected_to_data_portal_page() {

    }
    @Then("user verifies the label on data portal page")
    public void user_verifies_the_label_on_data_portal_page() {
        dataPortalPage.verifyDataPortalPage();
    }

    @And("user {string} the cookies banner if shown")
    public void userTheCookiesBannerIfShown(String choice) {
        homePage.acceptCookieButton();
    }
}
