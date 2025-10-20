package stepDefinitions;


import base.BaseTest;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.InventoryPage;

public class AddHighestPriceSteps extends BaseTest {

    InventoryPage inventoryPage;

    @Then("User identifies and adds the highest priced item to the cart")
    public void user_adds_highest_priced_item() {
        inventoryPage = new InventoryPage(driver);
        inventoryPage.addHighestPricedItemToCart();
    }

    @Then("User verifies the highest priced item is added successfully")
    public void user_verifies_item_added() {
        Assert.assertTrue(inventoryPage.isCartUpdated(),
                " The highest priced item was not added successfully!");
    }
}
