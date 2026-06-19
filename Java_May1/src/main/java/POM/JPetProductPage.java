package POM;


import org.openqa.selenium.*;

public class JPetProductPage {

    WebDriver driver;

    public JPetProductPage(WebDriver driver) {
        this.driver = driver;
    }

    By addToCart = By.linkText("Add to Cart");

    public void addToCart() {
        driver.findElement(addToCart).click();
    }
}