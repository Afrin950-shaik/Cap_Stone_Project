package Java_May1.Java_May1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import util.BaseClass;

public class SelectDropdown extends BaseClass{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		invokeBrowser("edge");
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		WebElement select = driver.findElement(By.name("dropdown-class-example"));
		Select sel = new Select(select);
		Thread.sleep(1000);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		sel.selectByValue("option2");
		Thread.sleep(1000);
		sel.selectByVisibleText("Option3");
		driver.quit();

	}

}
