package RediffTCs;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import RediffPage.RediffHomePage;
import RediffPage.RediffLoginPage;
import testNG.log4jDemo;
import util.BaseClass;
import util.ExtentManager;

import javax.security.auth.login.LoginContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.annotations.Parameters;

 
public class RediffTC1 extends BaseClass{
	private static final org.apache.logging.log4j.Logger logger = LogManager.getLogger(log4jDemo.class);
	RediffHomePage rhp;
	RediffLoginPage rlp;
	ExtentReports extent;
	ExtentTest test;

	@Parameters({"browser"})
	@BeforeMethod
	public void setUp(String browser)
	{
		 extent = ExtentManager.getReportInstance();

	      
	       test = extent.createTest("OrangeHRM Login Test");

		invokeBrowser(browser);		
	}
	
	
	@Test
	public void rediffTC1() throws InterruptedException
	{

	    logger.info("Test started");
		driver.get("https://www.rediff.com/");
		//How to perform actions on home page
		rhp = new RediffHomePage(driver);
		rhp.news().click();//click the new link
		Thread.sleep(2000);
		//redifflogin page
		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		rlp = new RediffLoginPage(driver);//calling the home page class
		rlp.userName().sendKeys("admin");
		rlp.password().sendKeys("admin123");
		logger.info("Login successful");
		Thread.sleep(2000);
		rlp.rediffHome().click();//link-> Home page
		 logger.info("Test completed");
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException
	{
		closeBrowser();
		extent.flush(); 
	}
	
}