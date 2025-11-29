package com.PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipKart {

	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		FlipKartRepo repo = new FlipKartRepo(w);
		repo.get("https://www.flipkart.com/");
		repo.EnterSearch("samsung phone");
		repo.Product();
		repo.windowHandle();
		Thread.sleep(2000);
		repo.maximize();
		repo.addToCart();
		repo.globalWait(10);
		repo.placeOrder();

	}

}
