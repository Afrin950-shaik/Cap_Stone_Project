package Java_May1.Java_May1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.*;
import util.BaseClass;

public class MultipleWindows extends BaseClass{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");
		driver.get("https://accounts.google.com/v3/signin/accountchooser?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ddm=1&ec=asw-gmail-globalnav-signin&flowEntry=AccountChooser&flowName=GlifWebSignIn&service=mail&dsh=S1396332267%3A1772438750488400%22");
		System.out.println(driver.getTitle());
		WebElement helpLink=driver.findElement(By.linkText("Help"));
		WebElement PrivacyLink=driver.findElement(By.linkText("Privacy"));
		WebElement TermsLink=driver.findElement(By.linkText("Terms"));
		String parentWindow = driver.getWindowHandle();
		helpLink.click();
		Thread.sleep(5000);
		PrivacyLink.click();
		TermsLink.click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.numberOfWindowsToBe(4));

		Set<String> allWindows=driver.getWindowHandles();

		for (String window : allWindows) {
		
		    if (!window.equals(parentWindow)) {
		        driver.switchTo().window(window);
		
		        System.out.println("Child Window Title: " + driver.getTitle());
		    }
		}


		driver.quit();
		
	}

}
