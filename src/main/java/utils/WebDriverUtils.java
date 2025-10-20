package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class WebDriverUtils {

    private WebDriver driver;

    public WebDriverUtils() {
        this.driver = DriverManager.getDriver(); //
    }

    public void click(By locator) {
        waitAndFind(locator).click();
    }

    public void type(By locator, String text) {
        WebElement el = waitAndFind(locator);
        el.clear();
        el.sendKeys(text);
    }

    public String getText(By locator) {
        return waitAndFind(locator).getText();
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitAndFind(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public WebElement waitAndFind(By locator) {
        return driver.findElement(locator); // simple; implicit wait used
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void takeScreenshot(String filePath) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File(filePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
