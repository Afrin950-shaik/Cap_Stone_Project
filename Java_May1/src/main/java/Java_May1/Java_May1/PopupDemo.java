package Java_May1.Java_May1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import util.BaseClass;
 
public class PopupDemo extends BaseClass{
 
	public static void main(String[] args) throws InterruptedException {
		// invoke Browser
		invokeBrowser("edge");
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//Click the btn to handle the alerts
		driver.findElement(By.id("alertbtn")).click();
		Thread.sleep(1000);
		Alert alert = driver.switchTo().alert();
		//driver.switchTo().alert().accept();//switch to alert and click on ok btn
		alert.accept();
		
		driver.quit();
	}
 
}
 
 
