package com.frameworkpages;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import utility.BrowserFactory;
import utility.ConfigureDataProvider;
import utility.ExcelDataReader;
import utility.Helper;

public class BaseClass {
	public WebDriver driver;
	public utility.ExcelDataReader excel;
	public ConfigureDataProvider config;

	
@BeforeSuite
public void Setup() {
	excel = new ExcelDataReader();
	config = new ConfigureDataProvider();
	
}
	
	
@BeforeClass
public void BrowserTest() {
	driver = BrowserFactory.BrowserOptions(driver, config.getBrowser(), config.getAppURL());
	
}
@AfterClass
public void tearDown() {
	BrowserFactory.quitBrowser(driver);
	
}
	public void tearDownMethod(ITestResult result) {
		if(result.getStatus()==ITestResult.FAILURE) {
			Helper.capturedScreenShot(driver);
		}
	}
}

