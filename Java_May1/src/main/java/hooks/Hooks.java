package hooks;

import java.io.IOException;
import java.time.Duration;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import util.ScreenshotUtil;
public class Hooks {
 
    public static WebDriver driver;
 
    @Before
    public void setup() {
 
        System.out.println("Launching browser...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    
    @After
    public void tearDown(Scenario scenario) throws InterruptedException, IOException
    {
    	ScreenshotUtil screenShot=new ScreenshotUtil();
    	if(scenario.isFailed()) {
    		
    	screenShot.takeScreenshot(driver, "HRMSHooks");
    	}
    	System.out.println("Closing the browser..");
    	Thread.sleep(4000);
    	driver.quit();
    }
}