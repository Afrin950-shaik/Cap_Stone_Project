package POM;


import org.openqa.selenium.*;

public class JPetCategoryPage {

    WebDriver driver;

    public JPetCategoryPage(WebDriver driver) {
        this.driver = driver;
    }

    By firstProduct = By.xpath("//a[contains(text(),'FI-SW-01')]");

    public void selectProduct() {
        driver.findElement(firstProduct).click();
    }
}