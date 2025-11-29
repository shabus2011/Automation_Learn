package com.TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionDemo {
	
	WebDriver w;
	
	@BeforeMethod
	
	public void launchBrowser()
	{
		w = new ChromeDriver();
		w.get("https://turboviplay.com/login");
			
	}
	
	@Test
	
	public void invalidLogin()
	{
		w.findElement(By.id("email")).sendKeys("fskghkifsks");
		w.findElement(By.id("password")).sendKeys("sdkghskdhgsdg");
		w.findElement(By.id("btn-login")).click();
		
		String errorMesg = w.findElement(By.cssSelector("div[class=\"text-danger mt-1 ms-2\"]")).getText().trim();
		//Hard Assertion  ---- it will stop if assertion fails 
		
		/*
		 * Assert.assertEquals(errorMesg, "Incorrect login email"); 
		 * String acTitle = w.getTitle(); 
		 * Assert.assertEquals(acTitle, "Log In - Turbo VIPlay");
		 * Assert.assertEquals(w.getCurrentUrl(), "https://turboviplay.com/login");
		 */
		
		//Soft Assertion  -- it will still execute if assertion fails 
		
		SoftAssert Assert= new SoftAssert();
		Assert.assertEquals(errorMesg, "Incorrect login email");
		String acTitle = w.getTitle(); 
	    Assert.assertEquals(acTitle, "Log In - Turbo VIPlay");
		Assert.assertEquals(w.getCurrentUrl(), "https://turboviplay.com/login");
		Assert.assertAll();  // this will show me the result of assertion in case it fails 
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		w.close();
	}
	
	

}
