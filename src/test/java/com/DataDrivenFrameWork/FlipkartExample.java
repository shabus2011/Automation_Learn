package com.DataDrivenFrameWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FlipkartExample {

	public static void main(String[] args) throws Exception{
		
		WebDriver w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
	
		Thread.sleep(2000);
		w.findElement(By.cssSelector("a[aria-label=\"TVs & Appliances\"]")).click();
		Actions alt = new Actions(w);
		
		WebElement tvs = w.findElement(By.xpath("//*[@class=\"bpjkJb\"]/span[2]"));
		alt.moveToElement(tvs).perform();
		
		Thread.sleep(1000);
		
		
		w.findElement(By.linkText("Washing Machine")).click();
		
		
		
		
		
	}

}
