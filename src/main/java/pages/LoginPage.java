package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ConfigReader;
import utils.LocatorReader;
import utils.WebDriverUtils;
import org.openqa.selenium.By;

public class LoginPage {
    WebDriver driver;
    WebDriverUtils utils;
    LocatorReader locators;

    // Using PageFactory for elements (kept as examples; we will also support dynamic locator usage)
    @FindBy(id = "user-name")
    WebElement usernameFieldPF;

    @FindBy(id = "password")
    WebElement passwordFieldPF;

    @FindBy(id = "login-button")
    WebElement loginButtonPF;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.utils = new WebDriverUtils();
        this.locators = new LocatorReader("loginPage");
        PageFactory.initElements(driver, this);
    }

    public void navigateToApp(String urlKey) {
        String url = ConfigReader.get(urlKey);
        driver.get(url);
    }

    // Preferred: use PageFactory fields
    public void loginUsingPageFactory(String username, String password) {
        usernameFieldPF.clear();
        usernameFieldPF.sendKeys(username);
        passwordFieldPF.clear();
        passwordFieldPF.sendKeys(password);
        loginButtonPF.click();
    }

    // Alternate: use dynamic locators from properties (works if PageFactory not preferred)
    public void login(String username, String password) {
        utils.type(By.xpath(locators.get("usernameField")), username);
        utils.type(By.xpath(locators.get("passwordField")), password);
        utils.click(By.xpath(locators.get("loginButton")));
    }

    public boolean isProductPageVisible() {
        return utils.isDisplayed(By.xpath(locators.get("productsLabel")));
    }
}
