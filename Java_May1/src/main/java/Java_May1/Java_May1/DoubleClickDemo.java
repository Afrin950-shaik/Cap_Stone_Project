package Java_May1.Java_May1;
import java.io.IOException;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
 
import util.BaseClass;
 
public class DoubleClickDemo extends BaseClass{
 
	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");
		driver.get("https://demoqa.com/buttons");
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		WebElement btnElmt = driver.findElement(By.id("doubleClickBtn"));
		act.doubleClick(btnElmt).perform();//performing the action
		Thread.sleep(2000);
		driver.quit();
	}
 
}
