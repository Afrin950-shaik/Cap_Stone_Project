package testNG;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;
import util.ExtentManager;
import util.BaseClass;

public class OrangeHRMSFluentWait extends BaseClass {

    ExtentReports extent;
    ExtentTest test;


@Parameters("browser")
@BeforeMethod
public void setup(String browser) throws IOException {

    
    System.out.println(browser);

    loadProperties();

    extent = ExtentManager.getReportInstance();

      
       test = extent.createTest("OrangeHRM Login Test");

    invokeBrowser(browser);
}


    @Test
    public void HRMSlogin() {
    	  driver.get(prop.getProperty("url"));
        driver.findElement(By.name("username"))
                .sendKeys(prop.getProperty("username"));

        driver.findElement(By.name("password"))
                .sendKeys(prop.getProperty("password"));

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        test.info("Login clicked");

        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofSeconds(3));

        WebElement dropdown = wait.until(
                d -> d.findElement(By.xpath("//p[@class='oxd-userdropdown-name']"))
        );

        dropdown.click();
        test.pass("Login successful");

        driver.findElement(By.linkText("Logout")).click();

        test.pass("Logout successful");
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        closeBrowser();
        extent.flush(); 
    }
}