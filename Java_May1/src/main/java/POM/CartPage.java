package POM;

import org.openqa.selenium.*;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartTable = By.xpath("//table");

    public boolean isCartDisplayed() {
        return driver.findElement(cartTable).isDisplayed();
    }
}