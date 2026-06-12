package com.Framework.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	WebDriver driver;
	
	public void LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	@FindBy(id = "log_email")
	WebElement email;
	
	@FindBy(id = "log_password")
	WebElement password;
	
	@FindBy(xpath= "//input[@name='log_submit']")
	WebElement loginbtn;
	
	//Create method
	public void login_Easycalculation(String username, String pass)
	{
		email.sendKeys(username);
		password.sendKeys(pass);
		loginbtn.click();
	}
}
