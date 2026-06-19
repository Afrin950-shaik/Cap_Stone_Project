package Java_May1.Tables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
 
import util.BaseClass;
 
public class TableDemo extends BaseClass{
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		invokeBrowser("chrome");
		driver.get("https://demo.guru99.com/test/web-table-element.php");
 
		//Total no of columns and rows
		List<WebElement> columns = driver.findElements(By.xpath("//table[@class='dataTable']/thead/tr/th"));
		int size = columns.size();
		System.out.println("No of columns: "+size);
 
		//find the total no rows
		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr"));
		int totalrows = rows.size();
		System.out.println("Total no of rows: "+totalrows);
 
 
		//do nested loop using x & y to loop through all the records in a table

		for (int i = 0; i < rows.size(); i++) {

			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));

			for (int j = 0; j < cols.size(); j++) {

        String cellText = cols.get(j).getText();

        if (cellText.equals("PI Industries")) {
            System.out.println("Found PI Industries at Row: " +(i+1)+" Column: " + (j+1));
            break;
        }
			}
		}
		driver.quit();
		
 
 
		
 
	}
 
}
 