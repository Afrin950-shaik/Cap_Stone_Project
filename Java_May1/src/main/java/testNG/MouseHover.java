package testNG;


import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import util.BaseClass;

public class MouseHover extends BaseClass{
	@BeforeClass
	public void openBrowser() {
		invokeBrowser("chrome");
	}
	
	@Test
	public void toolTip() {
		driver.navigate().to("https://jqueryui.com/tooltip/");

        driver.switchTo().frame(0);

		WebElement age=driver.findElement(By.id("age"));
		Actions actions=new Actions(driver);
		actions.moveToElement(age).perform();
		String title=age.getAttribute("title");
		System.out.println(title);
		
	}
	@AfterClass
	public void close() throws InterruptedException {
		closeBrowser();
	}

	

}
