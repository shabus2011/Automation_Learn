package com.TestNg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ParallelDemo {
	
	ThreadLocal<WebDriver> w = new ThreadLocal<WebDriver>();
	
	@BeforeMethod
	
	public void launchBrowser() throws Exception
	{
		w.set(new ChromeDriver());
		
	}
	
	@Test
	public void google() throws Exception
	{
		w.get().get("https://www.google.com/");
		Thread.sleep(4000);
	}
	
	@Test
	public void facebook()throws Exception
	{
		w.get().get("https://www.facebook.com/");
		Thread.sleep(4000);
	}
	
	
	@AfterMethod
	
	public void closeBrowser()
	{
		w.get().quit();
	}

}
