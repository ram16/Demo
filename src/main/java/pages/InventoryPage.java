package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WebDriverUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InventoryPage {

    WebDriver driver;
    WebDriverUtils utils;

    @FindBy(css = ".inventory_item")
    List<WebElement> inventoryItems;

    @FindBy(css = ".shopping_cart_badge")
    WebElement cartBadge;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new WebDriverUtils();
    }

    public void addHighestPricedItemToCart() {
        List<Double> prices = new ArrayList<>();
        List<WebElement> priceElements = driver.findElements(By.cssSelector(".inventory_item_price"));

        for (WebElement price : priceElements) {
            prices.add(Double.parseDouble(price.getText().replace("$", "").trim()));
        }

        double maxPrice = prices.stream().max(Comparator.naturalOrder()).orElse(0.0);

        // Find the price element with max value and click corresponding Add to Cart button
        for (WebElement item : inventoryItems) {
            String priceText = item.findElement(By.cssSelector(".inventory_item_price")).getText().replace("$", "").trim();
            if (Double.parseDouble(priceText) == maxPrice) {
                WebElement addButton = item.findElement(By.cssSelector(".btn_inventory"));
                utils.scrollToElement(addButton);
                addButton.click();
                System.out.println("Added highest priced item: $" + maxPrice);
                break;
            }
        }
    }

    public boolean isCartUpdated() {
        try {
            return cartBadge.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
