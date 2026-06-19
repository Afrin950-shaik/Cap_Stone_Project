package Java_May1.Tables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import util.BaseClass;

public class WebTable extends BaseClass{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement> cols=driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr/th"));
		int size=cols.size();
		System.out.println("No of columns: "+size);
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr"));
		int totalrows = rows.size();
		System.out.println("Total no of rows: "+totalrows);
		for(int i=0;i<cols.size();i++)
		{
			System.out.println(cols.get(i).getText());
		}
		

		for(int i=0;i<rows.size();i++)
		{
			System.out.println(rows.get(i).getText());
		}
		
		
		driver.quit();
	
		
	}

}
