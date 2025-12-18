package tests;


import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;


import java.util.Collections;
import java.util.List;


public class SauceDemoTest extends BaseTest {


    @Test
    public void completeFlowTest() {
        LoginPage login = new LoginPage(driver);
        InventoryPage inventory = new InventoryPage(driver);
        CartPage cart = new CartPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);


        login.login("standard_user", "secret_sauce");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory"),
                "Login failed: Inventory page not loaded"
        );



        Assert.assertTrue(
                inventory.isTitleDisplayed(),
                "Products title is not displayed"
        );



        inventory.sortByNameAZ();
        List<String> names = inventory.getProductNames();
        List<String> sortedNames = names.stream().sorted().toList();

        Assert.assertEquals(
                names,
                sortedNames,
                "Product names are not sorted alphabetically"
        );



        inventory.sortByPriceHighToLow();
        List<Double> prices = inventory.getProductPrices();
        List<Double> sortedPrices = prices.stream().sorted(Collections.reverseOrder()).toList();

        Assert.assertEquals(
                prices,
                sortedPrices,
                "Product prices are not sorted high to low"
        );



        inventory.addFirstProductToCart();
        Assert.assertEquals(inventory.getCartCount(), "1");


        inventory.openCart();

        Assert.assertEquals(
                inventory.getCartCount(),
                "1",
                "Cart badge count is incorrect"
        );



        cart.checkout();
        checkout.enterDetails("Neeraj", "Kurmi", "123456");
        checkout.finishOrder();


        Assert.assertTrue(
                checkout.isOrderSuccessful(),
                "Order confirmation message not displayed"
        );
    }
    }