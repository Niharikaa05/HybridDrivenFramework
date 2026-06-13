package com.frameworkpages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	WebDriver driver;

	LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(id = "log_email")
	WebElement email;

	@FindBy(name = "log_password")
	WebElement password;

	@FindBy(xpath = "//input[@name='log_submit']")
	WebElement loginbtn;

	public void login_easycal(String username, String pass) {
		email.sendKeys(username);
		password.sendKeys(pass);
		loginbtn.click();

	}

}
