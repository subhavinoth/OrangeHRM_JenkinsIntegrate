package testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseClassSetup.BaseClass;

public class PageURL extends BaseClass {
	
	WebDriver driver;
	
	@Test
	public void getURL() {
		
		driver = getDriver();
		logger.info("Received the driver instance from Baseclass post browser setup for testcase2");
	  String URL = driver.getCurrentUrl();
		logger.info("URL is captured from the browser");
	}
	
	
	//newly added file
	
	
	

}
