package util;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String screenshotName) throws IOException {

            // Take screenshot and store as file
        	 TakesScreenshot ts = (TakesScreenshot) driver;
		        File source = ts.getScreenshotAs(OutputType.FILE);

		        File destination = new File("C:\\Users\\RA20695709\\eclipse-workspace\\Java_May1\\screenshot\\"+screenshotName+".png");
		        FileHandler.copy(source, destination);
				//return screenshotName;

		
	}
            

        }