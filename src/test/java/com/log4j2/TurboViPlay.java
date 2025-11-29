package com.log4j2;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.TestNg.DataProviderStorage;

public class TurboViPlay {

	Logger log;
	WebDriver w;

	@BeforeClass
	public void launchBrowser()
	{
		log=LogManager.getFormatterLogger();
		log.info("Chrome browser has been launch");
		w = new ChromeDriver();
		if(w!=null)
		{
			w.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			log.info("global wait for 3 sec till every element is loaded");
		}
		else
		{
			log.error("Chrome browser is been not started or has been closed");
		}
	}

	@BeforeMethod
	public void NavigateToLogin()
	{
		if (w!=null) {
			w.get("https://turboviplay.com/login");
			log.info("User has been redirected to turboViplay site");

		} else {
			log.error("Chrome browser is been not started or has been closed");

		}

	}

	@Test(dataProviderClass = DataProviderStorage.class,dataProvider = "login")

	public void verifyLogin(String username,String password)
	{
		if(w!=null)
		{

			w.findElement(By.id("email")).sendKeys(username);
			w.findElement(By.id("password")).sendKeys(password);
			w.findElement(By.id("btn-login")).click();

			SoftAssert soft = new SoftAssert();
			soft.assertEquals(w.getCurrentUrl(), "https://turboviplay.com/dashboard");
			soft.assertEquals(w.getTitle(), "Dashboard - Turbo VIPlay");
			//soft.assertEquals(w.findElement(By.id("info-name")).getText(), "falcon gaming");
			soft.assertAll();
		}
		else
		{
			log.error("Chrome browser is been not started or has been closed");
		}

	}


	@AfterMethod

	public void logout()
	{
		if(w!=null)
		{
			try {

				w.findElement(By.id("VIP")).click();
				log.info("Login successfull");
				log.info("Click on profile button");
				w.findElement(By.linkText("Logout")).click();
				log.info("Click on logout button");

			} catch (Exception e) {
				log.error("User login failed");
			}
		}else
		{
			log.error("Chrome browser is been not started or has been closed");
		}
	}


	@AfterClass
	public void closeBrowser()
	{if (w!=null) {
		w.quit();
		log.info("Browser has been closed by the user");

	} else {
		log.error("Chrome browser is been not started or has been closed");

	}

	}	


}
