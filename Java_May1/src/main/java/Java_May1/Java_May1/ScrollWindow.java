package Java_May1.Java_May1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
 
import util.BaseClass;
 
public class ScrollWindow extends BaseClass{
 
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//scroll down by pixels - 2000
		js.executeScript("window.scrollBy(0,2000)");
		System.out.println("Scrolled down");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("REST ")).click();
	}
 
}