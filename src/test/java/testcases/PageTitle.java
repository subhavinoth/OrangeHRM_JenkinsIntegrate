package testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseClassSetup.BaseClass;

public class PageTitle extends BaseClass {
	
	WebDriver driver;
	
	@Test(dataProvider="title")
	public void getTitle(String expectedTitle) {
		
		driver = getDriver();
		logger.info("Received the driver instance from Baseclass post browser setup");
		String title = driver.getTitle();
		logger.info("Title is captured from the browser");
		Assert.assertEquals(title, expectedTitle,"Values are not matching");		
	}
	
	
	@DataProvider(name="title")
	public String[] getData() {
		//String[] expected = {"OrangeHRM","Dummy","orangeHRM"};
		String[] expected = {"OrangeHRM"};
		return expected;
	}

}
