package com.PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class SwiggyRepo {

	Actions act ;

	public SwiggyRepo(WebDriver w) {

		PageFactory.initElements(w, this);
		act = new Actions(w);


	}

	//Element

	@FindBy(css="input[name=\"location\"]") 
	private WebElement location;

	// Was not getting unique div class hence i use xpath 
//	//*[@class="_2NKIb"]/div[3]
	@FindBy(xpath="//*[@id=\"root\"]/div[1]/div/div/div[2]/div[2]/div[1]/div/div[3]/div[2]/div[2]")
	private WebElement selectLocation;


	@FindBy(css="img[src=\"https://media-assets.swiggy.com/swiggy/image/upload/fl_lossy,f_auto,q_auto/PC_Mweb/Biryani.png\"]")
	private WebElement selectImage;


	/*
	 * @FindBy(css="img[alt=\"Charcoal Eats - Biryani And Beyond\"]") private
	 * WebElement selectResImage;
	 */
	
	
	 @FindBy(css="a[class=\"sc-fWKdJz cEsQKC\"]") private
	 List<WebElement>  selectResImage;
	 
	 
	
	 
	//alt="Charcoal Eats - Biryani & Beyond"
	
	
	/*
	 * @FindBy(css="div[class=\"sc-aXZVg brETgz\"]") private WebElement
	 * selectRestaurant;
	 */
	
	@FindBy(css="button[class=\"sc-gbWBZM qXrTh\"]")
	private WebElement menusearch;

	@FindBy(css="div[class=\"sc-aXZVg hwUmr\"]")
	private WebElement bestSeller;

 	 @FindBy(xpath="/html/body/div[2]/div/div/div[1]/div[2]/div/div/div/div[1]/div/button[2]/div")
	 private WebElement addIconimage;
 	 
 //	/html/body/div[2]/div/div/div[1]/div[2]/div/div/div/div[1]/div/button[2]
 	
	 //button[class="sc-dFSzXC jBHFnd"]
	 
	 @FindBy(css="img[alt=\"Charcoal Paneer Biryani (Serves 1)\"]")
	 private WebElement selDishCharPanBirServ1;
	 

	  
	@FindBy(xpath="//*[@id=\"cid-Recommended\"]/div[2]/div/div/div[1]/div/div[2]")  // xpath 
	private WebElement addDish;
	
	//*[@id="cid-Recommended"]/div[2]/div/div[1]/div[1]/div/div[2]/button/img
	  
	@FindBy(css="div[data-testid=\"style-check-box\"]") 
	private WebElement selectCheckbox;
	
	
	@FindBy(css="button[data-cy=\"customize-footer-add-button\"]")
	private WebElement addItemCart;
	
	@FindBy(css="button[aria-label=\"Close\"]")
	private WebElement close;
	
	
	  @FindBy(css="a[href=\"/checkout\"]") private WebElement addCart;
	 
	
	/*
	 * @FindBy(xpath="//*[@id=\"root\"]/div[1]/header/div/div/ul/li[1]/div/div/div")
	 * private WebElement addCart;
	 */
	
	/*
	 * @FindBy(css="div[class=\"_2mTTM\"]") private WebElement addCart;
	 */
	
	
	@FindBy(css="button[data-testid=\"menu-view-cart-footer\"]")
	private WebElement viewCart;
	 
	
	//Set of Action 


	public void searchLocation(String searchLocation)
	{

		this.location.sendKeys(searchLocation,Keys.ENTER);
	}

	public void selectLocation()
	{
		System.out.println("I am in checkbox ");

		if(selectLocation.isSelected())
		{
			System.out.println("Checkbox is already selected");
		}
		else
		{
			selectLocation.click();
		}

	}

	public void selectFood()
	{


		String src = selectImage.getAttribute("src");

		System.out.println("Tag name --"+src);

		if(src.contains("Biryani")) {


			act.moveToElement(selectImage).click().perform();

			System.out.println("I have selected the correct food biryani");

		} else {

			if (src.contains("Cake")) {
				System.out.println("Morning Breakfast I am in Poha");
				act.moveToElement(selectImage).click().perform();


			}
			else
			{

				System.out.println("It is not biryani"); }
		}


	}


	public void selectRestuarant()
	{
		//System.out.println("REstaurant image--"+selectResImage.getAttribute("alt"));

		for (WebElement resImage : selectResImage) {
			
			if (resImage.getText().contains("Charcoal Eats")) {
				resImage.click();
				System.out.println("resImage TExt"+resImage.getText());
				break;
			}
			
		}
		
		/*
		 * if(selectResImage.getText().contains("Charcoal Eats")) {
		 * 
		 * selectResImage.click(); System.out.println(
		 * "I have selected "+selectResImage.getText()); }
		 */
		 

		/*
		 * if(selectResImage.getAttribute("alt").
		 * contains("Charcoal Eats - Biryani & Beyond")) {
		 * 
		 * selectResImage.click(); System.out.println(
		 * "I have selected "+selectResImage.getText()); } else {
		 * 
		 * if("Desi Chai with Mom's Poha".contains(selectResImage.getAttribute("alt")))
		 * { selectResImage.click(); System.out.println(
		 * "I have selected poha restaurant"+selectResImage.getText());
		 * 
		 * }
		 * if("Sri Krishna Sweets".equalsIgnoreCase(selectResImage.getAttribute("alt")))
		 * { selectResImage.click(); System.out.println(
		 * "I have selected restaurant"+selectResImage.getText()); } else {
		 * System.out.println("It is not correct restaurant");
		 * System.out.println("Restaurant is "+selectResImage.getText()); } }
		 */


	}


	public void selectBestSeller()
	{
		
		System.out.println("I am in bestSeller");
		//act.moveToElement(bestSeller).click().perform();
		bestSeller.click();
		
	}

	public void searchDish(String dishName)
	{
		menusearch.sendKeys(dishName, Keys.ENTER);
		System.out.println("I am in search ---");
	}

	public void addDish() 
	{

		
		System.out.println("I am into addDish");
		
		addDish.click();
		
			
	
	}
	public void addDishIcon()
	{
		System.out.println("I am into addiconimage link");
		addIconimage.click();
		
	}
	
	public void selectCheckbox()
	{
		System.out.println("Select Checkbox");
		selectCheckbox.click();
		
	}

	
	public void addItemCart()
	{
		System.out.println("I am in add Item Cart");
		addItemCart.click();
		
		
		
	}
	public void addCart()
	{
		System.out.println("I am in add Cart");
		act.moveToElement(addCart).perform();
	}

	public void viewCart()
	{
		System.out.println("I am in View Cart");
		viewCart.click();
	}
	
	public void close()
	{
		System.out.println("I am in close");
		close.click();
	}

}
