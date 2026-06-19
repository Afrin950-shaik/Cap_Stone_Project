package testNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import POM.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import util.BaseClass;
import util.ExtentManager;
import util.ScreenshotUtil;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class JPetStore extends BaseClass{

//public void handleAlertIfPresent(int timeoutSeconds) throws TimeoutException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
//
//    Alert alert = wait.until(ExpectedConditions.alertIsPresent());
//	alert.accept();
//	
//}

	Logger log = LogManager.getLogger(JPetStore.class);
    ExtentReports extent;
    ExtentTest test;
    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getReportInstance();
    }
    @BeforeMethod
    public void setup() {
       invokeBrowser("edge");
       driver.get("https://jpetstore.aspectran.com");
    }
    @Test //(enabled=false)
    public void signIn() throws IOException {
    	test=extent.createTest("Valid Signin");
    	driver.findElement(By.linkText("Sign In")).click();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
    	JpetSignIn signIn=new JpetSignIn(driver);
    	signIn.UserName().clear();
    	signIn.UserName().sendKeys("j2ee");
    	signIn.Password().clear();
    	signIn.Password().sendKeys("j2ee");
    	Actions actions = new Actions(driver);
    	WebElement button = driver.findElement(By.className("btn-primary"));
    	actions.moveToElement(button).perform();
    	button.click();
    	
    	//wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Welcome")));
    	ScreenshotUtil.takeScreenshot(driver,"Valid signIn");
    	log.info("Valid SignIn");
    	test.pass("SignIn Passed");
    }
    @Test //(enabled=false)
    public void FailedSignIn() throws IOException {
    	test=extent.createTest("Invalid Signin");
    	driver.findElement(By.className("btn-outline-light")).click();
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
    	
    	JpetSignIn signIn=new JpetSignIn(driver);
    	signIn.UserName().clear();
    	signIn.UserName().sendKeys("j2ee");
    	signIn.Password().clear();
    	signIn.Password().sendKeys("j2eed");


    	Actions actions = new Actions(driver);
    	WebElement button = driver.findElement(By.className("btn-primary"));
    	actions.moveToElement(button).perform();
    	button.click();
    	WebElement login= driver.findElement(By.className("alert-danger"));
    	//wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("SignOn failed")));
    	actions.moveToElement(login).perform();
    	ScreenshotUtil.takeScreenshot(driver,"Invalid Signin");
    	log.info("Invalid SigIn detected");
    	test.fail("SignIn Failed");
    }
    
    
    @Test //(enabled=false)
   public void testAddToCart() throws IOException {

            test = extent.createTest("Add to Cart Test");

            JPetBaseClass home = new JPetBaseClass(driver);
            JPetCategoryPage category = new JPetCategoryPage(driver);
            JPetProductPage product = new JPetProductPage(driver);
            CartPage cart = new CartPage(driver);
          
            log.info("Clicking Fish category");
            home.clickFish();
            test.pass("Clicked Fish category");

            log.info("Selecting product");
            category.selectProduct();
            test.pass("Product selected");

            log.info("Adding to cart");
            product.addToCart();
            test.pass("Item added to cart");

            log.info("Validating cart");
            Assert.assertTrue(cart.isCartDisplayed());
            ScreenshotUtil.takeScreenshot(driver,"Cart validation");

            test.pass("Cart validation successful");
            test.pass("Test case PASSED");

        }
    @Test
    public void OrderConfirmation() throws IOException, TimeoutException {
    	test =extent.createTest("Order Confirmation");
    	JPetOrder order=new JPetOrder(driver);
    	order.CheckOutPage();
    	log.info("Order is sent to checkout");
    	signIn();
    	//handleAlertIfPresent(10);
    	driver.findElement(By.className("btn-success")).click();
    	
    	Actions action=new Actions(driver);
    	WebElement proceedToCheckout=driver.findElement(By.linkText("Proceed to Checkout"));
    	action.moveToElement(proceedToCheckout).click().perform();


    	order.PaymentDetails();
    	log.info("Details are entered");
    

    	order.ConfirmDetails();
    	log.info("Order is confirmed");
    	test.pass("Order is confirmed");
    	ScreenshotUtil.takeScreenshot(driver, "Order is confirmed");
    }
    
    	

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @AfterSuite
    public void flushReport() {
        extent.flush(); 
    }
}