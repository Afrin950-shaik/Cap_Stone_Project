package Java_May1.Java_May1;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.*;
import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import util.BaseClass;
 
public class WikipediaDemo extends BaseClass{
	
	public static void main(String[] args) throws InterruptedException {
		try
		{
			
			invokeBrowser("chrome");
			driver.navigate().to("https://www.wikipedia.org/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(
					By.partialLinkText("English"))).click();

			 TakesScreenshot ts = (TakesScreenshot) driver;
			        File source = ts.getScreenshotAs(OutputType.FILE);

			        File destination = new File("C:\\Users\\RA20695709\\Pictures\\Screenshots");
			        FileHandler.copy(source, destination);

			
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
 
 