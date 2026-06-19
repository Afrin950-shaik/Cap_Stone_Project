package testNG;

import org.openqa.selenium.By;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import util.BaseClass;

public class PrpertiesDemoxml extends BaseClass {

    @BeforeClass
    public void openBrowser() {
        invokeBrowser("chrome");
    }

    @Test
    @Parameters({"userName", "password"})
    public void PropertiesDemo(String userName, String password) {

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println(userName);
        System.out.println(password);

        driver.findElement(By.name("username")).sendKeys(userName);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @AfterClass
    public void close() throws InterruptedException {
        closeBrowser();
    }
}
