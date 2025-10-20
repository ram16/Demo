package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import utils.ConfigReader;
import utils.WebDriverUtils;

public class LoginSteps extends BaseTest {

    LoginPage loginPage;
    WebDriverUtils utils;

    @Given("User launches the application {string}")
    public void user_launches_the_application(String urlKey) {
        loginPage = new LoginPage(driver);
        loginPage.navigateToApp(urlKey);
    }

    @When("User logs in with valid credentials {string} {string}")
    public void user_logs_in_with_valid_credentials(String userKey, String passKey) {
        String username = ConfigReader.get(userKey);
        String password = ConfigReader.get(passKey);
        // Demonstrate PageFactory usage
        loginPage.loginUsingPageFactory(username, password);
    }

    @Then("User should see the Products page")
    public void user_should_see_products_page() {
        Assert.assertTrue(loginPage.isProductPageVisible(), "Products page not visible!");
    }

    @And("A screenshot is captured as {string}")
    public void capture_screenshot(String name) {
        utils = new WebDriverUtils(driver);
        utils.takeScreenshot("target/screenshots/" + name + ".png");
    }
}
