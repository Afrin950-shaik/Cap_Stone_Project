package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JpetSignIn {
	WebDriver driver;
	public JpetSignIn(WebDriver driver) {
		this.driver=driver;
	}
	public WebElement UserName(){
		return driver.findElement(By.id("username"));
	}
	public WebElement Password() {
		return driver.findElement(By.id("password"));
	}
	public WebElement LoginBtn() {
		return driver.findElement(By.linkText("Sign In"));
	}
	
}
