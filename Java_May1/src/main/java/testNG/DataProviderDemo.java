package testNG;


import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import util.BaseClass;
import util.ScreenshotUtil;

public class DataProviderDemo extends BaseClass{
  @Test(dataProvider = "dp")
  public void f(String userName, String password) throws InterruptedException, IOException {
	  invokeBrowser("chrome");
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.findElement(By.name("username")).sendKeys(userName);
	  driver.findElement(By.name("password")).sendKeys(password);
	 Thread.sleep(2000);
	 
	 driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
	 ScreenshotUtil.takeScreenshot(driver, "DataProvider");
  }
 
  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
    	new Object[] { "Admin", "admin13" },
      new Object[] { "Admin", "admin123" }
      
    };
  }
}