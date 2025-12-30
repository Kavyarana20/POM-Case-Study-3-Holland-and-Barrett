package com.HollandandBarrett.testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.HollandandBarrett.page.LoginHollandandBarrett;

import Library.Reusability;
import Utility.Helper;

public class VerifyLogin {

	public WebDriver driver;
	@Test
	public void CheckValidUser() throws Exception
	{
		WebDriver driver = Helper. startBrowser("Chrome", "https://auth.hollandandbarrett.com/u/login?state=hKFo2SBvYjlpaTU0bEFFTWtYbGQ0WUxOMjNBUVgxMzktaHhucKFur3VuaXZlcnNhbC1sb2dpbqN0aWTZIHZZa1ZZSU8xT3hhYV9hYjl3STNDdmRhWTREWDB5ZGNso2NpZNkgSmwzRWF2a010RDNpcjhLOTNSTlM4TldBVVFKcks4bnI");
		Thread.sleep(5000);
		Reusability.capturedSceenShot(driver, "Step1. Login to Application");
		LoginHollandandBarrett loginHolland= PageFactory.initElements(driver, LoginHollandandBarrett.class);
		loginHolland.login_HollandandBarrett("diashwin79@gmail.com" , "Ashwin@220801");
		
		Thread.sleep(5000);
		
		
		Reusability.capturedSceenShot(driver, "Step2. Logout of the Application");
		
	}
	
}
