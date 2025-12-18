package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class CartPage {
    private WebDriver driver;


    private By cartItem = By.className("cart_item");
    private By checkoutBtn = By.id("checkout");


    public CartPage(WebDriver driver) {
        this.driver = driver;
    }


    public boolean isItemDisplayed() {
        return driver.findElement(cartItem).isDisplayed();
    }


    public void checkout() {
        driver.findElement(checkoutBtn).click();
    }
}