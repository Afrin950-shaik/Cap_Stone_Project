package POM;


import org.openqa.selenium.*;

public class JPetBaseClass {

    WebDriver driver;

    public JPetBaseClass(WebDriver driver) {
        this.driver = driver;
    }

    By fishLink = By.linkText("Fish");

    public void clickFish() {
        driver.findElement(fishLink).click();
    }
}

