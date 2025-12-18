package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class InventoryPage {
    private WebDriver driver;


    private By title = By.className("title");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By sortDropdown = By.className("product_sort_container");
    private By addToCartBtn = By.xpath("(//button[contains(text(),'Add to cart')])[1]");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");


    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }


    public boolean isTitleDisplayed() {
        return driver.findElement(title).isDisplayed();
    }


    public void sortByNameAZ() {
        new Select(driver.findElement(sortDropdown))
                .selectByVisibleText("Name (A to Z)");
    }


    public void sortByPriceHighToLow() {
        new Select(driver.findElement(sortDropdown))
                .selectByVisibleText("Price (high to low)");
    }


    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement e : driver.findElements(productNames)) {
            names.add(e.getText());
        }
        return names;
    }


    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement e : driver.findElements(productPrices)) {
            prices.add(Double.parseDouble(e.getText().replace("$", "")));
        }
        return prices;
    }


    public void addFirstProductToCart() {
        driver.findElement(addToCartBtn).click();
    }


    public String getCartCount() {
        return driver.findElement(cartBadge).getText();
    }


    public void openCart() {
        driver.findElement(cartIcon).click();
    }
}