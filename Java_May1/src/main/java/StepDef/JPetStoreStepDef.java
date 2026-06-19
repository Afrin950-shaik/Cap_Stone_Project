package StepDef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import io.cucumber.java.en.*;

import POM.LoginPage;
import POM.JPetOrder;
import POM.JpetSignIn;

public class JPetStoreStepDef {

    WebDriver driver;
    LoginPage loginPage;
    JPetOrder order;

    
    @Given("User is on Home page")
    public void user_is_on_home_page() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();

        driver.get("https://jpetstore.aspectran.com");

        loginPage = new LoginPage(driver);
        loginPage.clickSignIn();
    }

    @When("User enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) {
    	JpetSignIn signIn=new JpetSignIn(driver);
    	signIn.UserName().clear();
    	signIn.UserName().sendKeys(username);
    	signIn.Password().clear();
    	signIn.Password().sendKeys(password);
    	Actions actions = new Actions(driver);
    	WebElement button = driver.findElement(By.className("btn-primary"));
    	actions.moveToElement(button).perform();
    	button.click();
    }

    @Then("user login is {string}")
    public void validate_login_result(String result) {

        if (result.equalsIgnoreCase(result)) {
            Assert.assertTrue(driver.getPageSource().contains("Welcome"));
            driver.quit();
        }
        else if (result.equalsIgnoreCase("fail")) {
            Assert.assertFalse(driver.getPageSource().contains("Invalid"));
            driver.quit();
        }
    }

    @When("user clicks login button")
    public void user_clicks_login_button() {
    	Actions actions = new Actions(driver);
    	WebElement button = driver.findElement(By.className("btn-primary"));
    	actions.moveToElement(button).perform();
    	button.click();
    	System.out.println("User logged in");
    }

    @Then("user should be logged in")
    public void user_should_be_logged_in() {
        Assert.assertTrue(driver.getPageSource().contains("Welcome"));
    }

    @When("user performs checkout process")
    public void user_performs_checkout() {
        order = new JPetOrder(driver);

        order.CheckOutPage();   
        order.PaymentDetails(); 
        order.ConfirmDetails();   
    }

    @Then("order should be placed")
    public void order_should_be_placed() {

    	 Assert.assertTrue(driver.getPageSource().contains("Thank you"));
    	 driver.quit();
    }
}
    
