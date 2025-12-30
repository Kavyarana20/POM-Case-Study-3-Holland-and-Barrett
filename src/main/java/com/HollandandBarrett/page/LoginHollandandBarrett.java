package com.HollandandBarrett.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginHollandandBarrett {
	WebDriver driver;
	public LoginHollandandBarrett (WebDriver driver)
	{
		this.driver= driver;
	}
	@FindBy (id= "username")
	WebElement email;
	
	@FindBy (name= "password")
	WebElement password;
	
	@FindBy (xpath= "//button[@name='action']")
	WebElement loginbtn;
	
	public void login_HollandandBarrett(String uname, String pass)
	{
		email.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}

}
