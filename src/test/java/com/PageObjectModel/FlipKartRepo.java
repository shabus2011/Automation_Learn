package com.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class FlipKartRepo extends MainCodeForFlipkart {
	private WebDriver w;
	 public FlipKartRepo(WebDriver w) {
		 
		 super(w);
		 this.w=w;
		
	}
	 Actions act;
	 
	 //Element --> in future find kar na hai
	 
	 private By search =By.name("q");
	 private By product1Design = By.className("CGtC98");
	 private By product2Design = By.className("rPDeLR");
	 private By product3Design = By.className("VJA3rP");
	 private By addToCart = By.cssSelector("button[class=\"QqFHMw vslbG+ In9uk2\"]");
	 private By placeOrder = By.cssSelector("button[class=\"QqFHMw zA2EfJ _7Pd1Fp\"]");
	 private By addToCartIcon = By.cssSelector("button[class=\"QqFHMw vslbG+ In9uk2 JTo6b7\"]");
	 private By viewCart = By.cssSelector("a[title=\"Cart\"]");
	 private By buyNow = By.cssSelector("button[class=\"QqFHMw vslbG+ _3Yl67G _7Pd1Fp\"]");
	 private By pinCode = By.id("pincodeInputId");
	 private By check = By.cssSelector("span[class=\"i40dM4\"]");
	 
	 
	 //Action --- > perform
	 
	 public void clearSearch()
	 {
		 w.findElement(search).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
	 }
	 
	 public void EnterSearch(String search)
	 {
		 w.findElement(this.search).sendKeys(search,Keys.ENTER);
	 }
	 
	 public void Product()
	 {
		 try {
			w.findElement(product1Design).click();
		} catch (Exception e) {
			try {
				w.findElement(product2Design).click();
			} catch (Exception e2) {
				w.findElement(product3Design).click();
			}
		}
	 }
	 
	 public void addToCart()
	 {
		 try {
			act = new Actions(w);
			WebElement addtoCart= w.findElement(addToCart);
			act.moveToElement(addtoCart).click().perform();
			
		} catch (Exception e) {
			w.findElement(addToCartIcon).click();
		}
	 }
	 
	 public void placeOrder()
	 {
		 act= new Actions(w);
		 WebElement placeorder=w.findElement(placeOrder);
		 act.moveToElement(placeorder).click().perform();
	 }
	 public void viewCart()
	 {
		 w.findElement(viewCart).click();
	 }
	 public void buyNow()
	 {
		 act= new Actions(w);
		 WebElement buyNow=w.findElement(this.buyNow);
		 act.moveToElement(buyNow).click().perform();
	 }
	 
	 public void pinCode(String pincode)
	 {
		// w.findElement(this.pinCode).sendKeys(pinCode);
		 w.findElement(this.pinCode).sendKeys(pincode);
	 }
	 public void check()
	 {
		 w.findElement(check).click();
	 }
	 public void submit()
	 {
		 w.findElement(this.search).submit();
	 }
	 public String addToCartText()
	 {
		 return w.findElement(addToCart).getText();
	 }

	 
}
