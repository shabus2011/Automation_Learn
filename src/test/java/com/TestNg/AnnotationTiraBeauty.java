package com.TestNg;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.PageObjectModel.TiraBeautyRepo;

public class AnnotationTiraBeauty {
	
	WebDriver w;
	TiraBeautyRepo repo;
	String main;
	
	@BeforeSuite
	public void launchBrowser()
	{
		w= new ChromeDriver();
		repo =new TiraBeautyRepo(w);
		
	}
	
	@BeforeTest
	public void navigateToTiraBeautySite()
	{
		w.get("https://www.tirabeauty.com/");
		w.manage().window().maximize();
	
		
	}
	
	@BeforeClass
	
		public void Search()
		{
			repo.searchEnter("Shampoo");
		}
		
	
	@BeforeMethod
	public void product () throws Exception
	{
		Thread.sleep(2000);
		repo.productClick();
		main =w.getWindowHandle();
		Set<String>multi =w.getWindowHandles();
		for(String mu:multi)
		{
			if(!mu.equals(main))
			{
				w.switchTo().window(mu);
			}
		}
	}
	
	@Test(priority = 1)
	
	public void addToBag() throws Exception
	{
		Thread.sleep(2000);
		repo.addToBag();
	}
	@Test(priority = 2)
	public void wishList() throws Exception
	{
		Thread.sleep(2000);
		repo.saveWishList();
	}
	@Test(priority =3)
	public void viewCart() throws Exception
	{
		Thread.sleep(2000);
		repo.viewCart();
	}
	
	@AfterMethod
	public void switchBacktoMainPage() throws Exception
	{
		Thread.sleep(2000);
		w.close();
		w.switchTo().window(main);
		
	}
	
	@AfterClass
	public void backToHomePage() throws Exception
	{
		Thread.sleep(2000);
		w.navigate().back();
	}
	
	@AfterTest
	public void closeBrowser() throws Exception
	{
		Thread.sleep(2000);
		w.quit();
	}

}
