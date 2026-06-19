package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;


public class JPetOrder {
	WebDriver driver;
	
	public JPetOrder(WebDriver driver) {
		this.driver=driver;
	}
	public void CheckOutPage() {
		 	JPetBaseClass home = new JPetBaseClass(driver);
		    JPetCategoryPage category = new JPetCategoryPage(driver);
		    JPetProductPage product = new JPetProductPage(driver);
		    CartPage cart = new CartPage(driver);
		    home.clickFish();
		    category.selectProduct();
		    product.addToCart();
		    
		    Actions action=new Actions(driver);
		    WebElement proceed=driver.findElement(By.linkText("Proceed to Checkout"));
		    action.moveToElement(proceed).click().perform();
		    
	}
	public void PaymentDetails() {
		 	Actions action=new Actions(driver);
		    WebElement continueBtn=driver.findElement(By.xpath("//button[text()='Continue']"));
		    action.moveToElement(continueBtn).click().perform();
	}
	
	public void ConfirmDetails() {
		 Actions action=new Actions(driver);
		 WebElement continueBtn=driver.findElement(By.xpath("//button[text()='Confirm']"));

		 action.moveToElement(continueBtn).click().perform();
	}
	
}