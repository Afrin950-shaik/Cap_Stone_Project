package Java_May1.Java_May1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import util.BaseClass;
import util.ScreenshotUtil;

public class ToolTip extends BaseClass{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");
		driver.get("https://jqueryui.com/tooltip/");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement ageBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("age")));
		Actions actions=new Actions(driver);
		

	}

}
