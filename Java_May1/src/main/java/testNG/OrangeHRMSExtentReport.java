package testNG;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import util.BaseClass;
import util.ScreenshotUtil;
import util.ExtentManager;

public class OrangeHRMSExtentReport extends BaseClass {

    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getReportInstance();
    }

    @Test(dataProvider = "dp")
    public void f(String userName, String password) throws InterruptedException, IOException {

        invokeBrowser("chrome");

        test = extent.createTest("Login Test - " + userName);

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        test.pass("Application Opened");

        driver.findElement(By.name("username")).sendKeys(userName);
        driver.findElement(By.name("password")).sendKeys(password);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));

        loginBtn.click();

        test.pass("Login button clicked");
    }

    @AfterMethod
    public void resultCapture(org.testng.ITestResult result) throws Exception {

        if (result.getStatus() == org.testng.ITestResult.FAILURE) {

            ScreenshotUtil screenShotUtil = new ScreenshotUtil();
            screenShotUtil.takeScreenshot(driver, "gg");

        }
    }

    @AfterSuite
    public void closeReport() {
        extent.flush();
    }

    @DataProvider
    public Object[][] dp() {
        return new Object[][] {
                { "Admin", "admin123" },
                { "Admin", "wrongpwd" },
                { "WrongUser", "admin123" }
        };
    }
}


//package testNG;
//
//import static org.testng.Assert.assertEquals;
//
//import java.io.IOException;
//import java.time.Duration;
// 
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterSuite;
//import org.testng.annotations.BeforeSuite;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
// 
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
// 
//import util.BaseClass;
//import util.ScreenshotUtil;
//import util.ExtentManager;
//
//public class OrangeHRMSExtentReport extends BaseClass{
//	
//	ExtentReports extent;
//	ExtentTest test;
//	
//	@BeforeSuite
//	public void setupReport() {
//        extent = ExtentManager.getReportInstance();}
//  @Test(dataProvider = "dp")
//  public void f(String userName, String password) throws InterruptedException, IOException {
//	  invokeBrowser("chrome");
//	  test = extent.createTest("Login Test - " + userName);
//	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//	  test.pass("Application Opened");
//	  driver.findElement(By.name("username")).sendKeys(userName);
//	  driver.findElement(By.name("password")).sendKeys(password);
//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//WebElement loginBtn = wait.until(
//        ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
//loginBtn.click();
//test.pass("Login button clicked");
//}
//  
//  @AfterMethod
//  public void resultCapture(org.testng.ITestResult result)
//          throws Exception {
//      if(result.getStatus()
//              == org.testng.ITestResult.FAILURE) {
//
//                  ScreenshotUtil screenshotUtil = new ScreenshotUtil();
//				  screenshotUtil.takeScreenshot(driver, result.getName());
//
//          test.fail(result.getThrowable());          //test.addScreenCaptureFromPath(screenshot);}
//      closeBrowser();
//  }
//  }
//  
//  @AfterSuite
//  public void closeReport() throws InterruptedException {
//
//      extent.flush();        
//      
//  }
//
// 
//  @DataProvider
//  
//  public Object[][] dp() {
//    return new Object[][] {
//    	new Object[] { "Admin", "admin123" },
//      new Object[] {"Admin","wrongpwd"},
//      new Object[] {"WrongUser","admin123"}
//      
//    };
//  }
//}
