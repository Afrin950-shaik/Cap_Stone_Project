package Java_May1.Java_May1;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import util.BaseClass;
 
public class PropertiesDemo extends BaseClass{
 
	public static void main(String[] args) throws IOException, InterruptedException {
		// Read the data from properties file
		FileInputStream fis = new FileInputStream("C:\\Users\\RA20695709\\eclipse-workspace\\Java_May1\\src\\main\\java\\Java_May1\\Java_May1\\details.properties");
		Properties prop = new Properties();//properties object
		prop.load(fis);
		String browser = prop.getProperty("browser");
		invokeBrowser(browser);
		driver.get(prop.getProperty("url"));
		driver.findElement(By.name("username")).sendKeys(prop.getProperty("userName"));
		driver.findElement(By.name("password")).sendKeys(prop.getProperty("password"));
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement element=wait.until(ExpectedConditions.elementToBeClickable(By.className("oxd-userdropdown-img")));
		
		element.click();
		driver.findElement(By.linkText("Logout")).click();
		Thread.sleep(3000);
		
		driver.quit();
		
		
	}
 
}