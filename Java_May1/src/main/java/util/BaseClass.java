package util;
 
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
 
public class BaseClass {
	
	public static WebDriver driver;
	public Properties prop;
	  public void loadProperties() throws IOException {
	        prop = new Properties();
	        FileInputStream fis = new FileInputStream
	        		("C:\\Users\\RA20695709\\eclipse-workspace\\Java_May1\\src\\main\\java\\Java_May1\\Java_May1\\details.properties");
	        prop.load(fis);
	    }

	
	public static void invokeBrowser(String browser)
	{
		if(browser.equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		else if(browser.equalsIgnoreCase("EDGE"))
		{
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}		
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}			
	}
 
	//close browser
	public static void closeBrowser() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}
}
 
 
