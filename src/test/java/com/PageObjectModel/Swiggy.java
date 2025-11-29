package com.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Swiggy {

	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.get("https://www.swiggy.com/");
		w.manage().window().maximize();
		SwiggyRepo sr = new SwiggyRepo(w);
		try {
			sr.searchLocation("Thane");
			Thread.sleep(2000);
			sr.selectLocation();
			Thread.sleep(2000);
			sr.selectFood();
			Thread.sleep(2000);
	
		} catch (Exception e) {
			System.out.println("Unable to find the restaurant and dish");
		}
		
		sr.selectRestuarant();
		Thread.sleep(2000);
		Thread.sleep(2000);
		sr.selectBestSeller();
		Thread.sleep(2000);
		sr.addDish();
		Thread.sleep(2000);
		sr.addDishIcon();
		Thread.sleep(2000);
		sr.selectCheckbox();
		sr.addItemCart();
		Thread.sleep(2000);
		sr.close();
		Thread.sleep(2000);
		sr.addCart();
		Thread.sleep(2000);
		sr.viewCart();
		






	}

}
