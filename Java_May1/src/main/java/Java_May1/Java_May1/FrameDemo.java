package Java_May1.Java_May1;

import org.openqa.selenium.By;

import util.BaseClass;

public class FrameDemo extends BaseClass{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");
		driver.get("file:///C:/Users/RA20695709/Downloads/iFrame/iFrame.html");
		driver.findElement(By.id("t1")).sendKeys("testing");
		
		//switch to a frame
		driver.switchTo().frame(0);
		driver.findElement(By.id("t2")).sendKeys("automation");
		driver.findElement(By.id("t3")).sendKeys("selenium");
		
		driver.switchTo().defaultContent();//main window
		Thread.sleep(2000);
		driver.findElement(By.id("t1")).clear();
		driver.findElement(By.id("t1")).sendKeys("Frame demo");
		
		//close browser
		closeBrowser();
		
		
		
		

	}

}
