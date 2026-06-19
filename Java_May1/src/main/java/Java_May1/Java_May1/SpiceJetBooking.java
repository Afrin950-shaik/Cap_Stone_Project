//package Java_May1.Java_May1;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import util.BaseClass;
//"ControlGroupSearchView_AvailabilitySearchInputSearchVieworiginStation1
//
//public class SpiceJetBooking extends BaseClass{
//
//	public static void main(String[] args) throws InterruptedException {
//		// TODO Auto-generated method stub
//		invokeBrowser("chrome");
//		driver.get("https://book.spicejet.com/");
//
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		WebElement from = driver.findElement(By.id("ControlGroupSearchView_AvailabilitySearchInputSearchVieworiginStation1_CTXT"));
//		
//		from.click();
//		from.sendKeys(Keys.ARROW_DOWN);
//		from.sendKeys(Keys.ARROW_DOWN);
//		from.sendKeys(Keys.ENTER);
//
//		WebElement To=driver.findElement(By.id("ControlGroupSearchView_AvailabilitySearchInputSearchViewdestinationStation1_CTXT"));
//		
//		To.click();
//		To.sendKeys(Keys.ARROW_DOWN);
//		To.sendKeys(Keys.ENTER);
//		To.click();
//		To.sendKeys(Keys.ENTER);
//		driver.findElement(By.id("ControlGroupSearchView_AvailabilitySearchInputSearchVieworiginStation1_CTXT")).);
//		
//		Thread.sleep(3000);
//		
//		
//		driver.quit();
//;
//
//	}
//
//}
