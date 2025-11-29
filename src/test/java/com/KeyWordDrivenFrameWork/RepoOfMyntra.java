package com.KeyWordDrivenFrameWork;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RepoOfMyntra extends MainCodeForMyntra
{
	public RepoOfMyntra(WebDriver w)
	{
		super(w);
		PageFactory.initElements(w, this);
	}
	@FindBy(className = "desktop-searchBar")
	private WebElement search;
	@FindBy(className = "product-product")
	private WebElement product;
	@FindBy (xpath = "//*[@class=\"size-buttons-size-buttons\"]/div/div/button")
	private List<WebElement> size;
	@FindBy(css= "div.pdp-add-to-bag.pdp-button.pdp-flex.pdp-center")
	private WebElement AddtoBag;
	@FindBy(className = "desktop-cart")
	private WebElement goTobag;
	@FindBy(className = "css-ibwr57")
	private WebElement placeOrder;
	
	public void EnterSearchData(String search)
	{
		this.search.sendKeys(search,Keys.ENTER);
	}
	
	public void ClearSearchData()
	
	{
		this.search.sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
	}
	
	public void SelectProduct()
	{
		product.click();
	}
	public void EnterSize(String size)
	{
		for(WebElement s: this.size)
		{
			if(s.getText().equals(size))
			{
				s.click();
				break;
			}
		}
	}
	
	public void AddToBag()
	{
		Actions act = new Actions(w);
		act.moveToElement(AddtoBag).click().perform();
	}
	
	public void GoToBag()
	{
		Actions act = new Actions(w);
		act.moveToElement(goTobag).click().perform();
	}
	
	
	public void PlaceOrder()
	{
		placeOrder.click();
	}
}
