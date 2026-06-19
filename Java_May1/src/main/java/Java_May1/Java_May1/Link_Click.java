package Java_May1.Java_May1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import util.BaseClass;

public class Link_Click extends BaseClass{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");
		driver.get("https://demoqa.com/links");
		Actions act=new Actions(driver);
		Thread.sleep(2000);
		WebElement link=driver.findElement(By.id("simpleLink"));
		act.click(link).perform();
		
		Thread.sleep(2000);
		driver.quit();
		

	}

}
