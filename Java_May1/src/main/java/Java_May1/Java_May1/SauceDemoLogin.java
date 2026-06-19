package Java_May1.Java_May1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import util.BaseClass;
import util.Screenshot;
public class SauceDemoLogin extends BaseClass{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));


            String actualTitle = driver.getTitle();
            String expectedTitle = "Swag Labs";
            System.out.println("Page Title: " + actualTitle);

            if (actualTitle.equals(expectedTitle)) {
                 System.out.println("Title validation PASSED");
            }
            else 
            {
                 System.out.println("Title validation FAILED");
                 }

		driver.quit();

	}

}
