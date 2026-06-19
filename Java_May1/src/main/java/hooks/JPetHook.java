package hooks;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class JPetHook {
	public static WebDriver driver;
	
	@Before
	public void setUp() {
		System.out.println("Launching the browser");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jpetstore.aspectran.com");
	}
	
	@After
	public void close() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
		
	}
	
}
