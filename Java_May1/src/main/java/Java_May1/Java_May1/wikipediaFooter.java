package Java_May1.Java_May1;
import java.io.IOException;
import java.time.Duration;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import util.ScreenshotUtil;
public class wikipediaFooter extends ScreenshotUtil{

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		List<WebElement> footers=driver.findElements(By.className("other-project"));
		int totalFooters=0;
		for(WebElement footer:footers) {

			WebElement link = footer.findElement(By.className("other-project-link"));
			String url = link.getAttribute("href");
            System.out.println("Text: " + link.getText());
            System.out.println("URL: " + url);
            totalFooters++;
			
		}
		takeScreenshot(driver,"test");
		System.out.println(totalFooters);
		
		
		driver.quit();
		

	}

}
