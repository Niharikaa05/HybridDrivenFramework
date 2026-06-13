package com.Framework.TestCases;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.frameworkpages.BaseClass;
import com.frameworkpages.LoginPage;

import utility.ExcelDataReader;

public class LoginEasyCalculation  extends BaseClass{
	@Test
	
	public void loginApp()throws Exception{
		ExcelDataReader excel = new ExcelDataReader();
		excel.getStringData("username and password", 0, 0);
		
		LoginPage loginRM = PageFactory.initElements(driver, LoginPage.class);
		loginRM.login_easycal(excel.getStringData("username and password", 0, 0),excel.getStringData("username and password", 0, 1));
	    Thread.sleep(1000);
	    
	}

}
