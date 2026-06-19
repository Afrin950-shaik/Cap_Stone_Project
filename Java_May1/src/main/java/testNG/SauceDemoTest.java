package testNG;

import java.io.IOException;
import org.openqa.selenium.By;
import org.testng.annotations.*;
import com.aventstack.extentreports.*;

import util.BaseClass;
import util.ExtentManager;
import util.PropertiesUtil;

public class SauceDemoTest extends BaseClass {

    ExtentReports extent;
    ExtentTest test;

    PropertiesUtil util;   

    @Parameters("browser")
    @BeforeMethod
    public void setup(@Optional("edge") String browser) throws IOException {

        invokeBrowser(browser);

        util = new PropertiesUtil();   
        util.loadProperties();

        extent = ExtentManager.getReportInstance();
        test = extent.createTest("SauceDemo Login Test");

        driver.get(util.prop.getProperty("url"));
    }

    @Test
    public void loginTest() {

        driver.findElement(By.id("user-name"))
              .sendKeys(util.prop.getProperty("username"));

        driver.findElement(By.id("password"))
              .sendKeys(util.prop.getProperty("password"));

        driver.findElement(By.id("login-button")).click();

        test.info("Login button clicked");

        boolean isDisplayed = driver.findElement(By.id("inventory_container")).isDisplayed();

        if (isDisplayed) {
            test.pass("Login successful");
        } else {
            test.fail("Login failed");
        }
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {

        closeBrowser();

            extent.flush();
        
    }
}