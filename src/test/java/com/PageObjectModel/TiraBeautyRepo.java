package com.PageObjectModel;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TiraBeautyRepo {
	public TiraBeautyRepo(WebDriver w) {

		PageFactory.initElements(w, this);


	}

	//Element
	
	
	@FindBy(css="input[id=\"search\"]")
	private WebElement search;
	
	@FindBy(css="a[class=\"product-wrap\"]")
	private WebElement product;
	
	@FindBy(css="button[class=\"custom-btn primary lg no-tap-highlight\"]")
	private WebElement addToBag;
	
	@FindBy(css="a[class=\"wishlist-icon\"]")
	private WebElement viewCart;
	
	@FindBy(css="button[class=\"custom-btn secondary lg no-tap-highlight\"]")
	private WebElement wishList;
	
	
	//Set of Action 
	
	public void searchEnter(String search)
	{
		this.search.sendKeys(search,Keys.ENTER);
	}
	
	public void searchClear()
	{
		search.clear();
	}
	
	public void productClick()
	{
		product.click();
	}
	public void addToBag()
	{
		addToBag.click();
	}
	
	public void viewCart()
	{
		viewCart.click();
	}
	
	public void saveWishList()
	{
		wishList.click();
	}
	
	
	
	
	
	



}
