package Java_May1.Java_May1;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

import com.google.common.io.Files;

import util.BaseClass;
 
public class RelativeLocatorDemo extends BaseClass{
	//static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		//  invoke the browser
		//Relative locator in selenium-4
		try
		{
			invokeBrowser("chrome");
			driver.navigate().to("https://www.way2automation.com/way2auto_jquery/index.php");
			//Relative locator concept - input tag above the select tag-> email
			WebElement email = driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.tagName("select")));
			//Relative locator concept - input tag below the select tag-> city
			WebElement city = driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.tagName("select")));
			email.sendKeys("roshan42@gmail.com");
			city.sendKeys("Hyd");


File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

File destFile = new File("./screenshot/screenshot-" + System.currentTimeMillis() + ".png");

// Create new folder
destFile.getParentFile().mkdirs();

Files.copy(src, destFile);

// Print path
System.out.println("Screenshot saved at: " + destFile.getAbsolutePath());


		}
		catch(Exception e)
		{
			System.out.println("Did not click on English link");	
			closeBrowser();
		}
		finally
		{
			System.out.println("We are done with try/catch block");
			closeBrowser();
		}
	}
}
 
 