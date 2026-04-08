package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(features = "classpath:features",
        glue = { "stepdef", "hooks" },
        plugin = { "pretty",
        "html:target/cucumber-reports", "json:target/json-reports" },
        publish = true)
public class IonTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
