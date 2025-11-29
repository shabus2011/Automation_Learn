package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.PageObjectModel.FlipKartRepo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FlipkartSearch {
	
	static WebDriver w;
	FlipKartRepo repo;

	@Given("launch an chrome browser")
	public void launch_an_chrome_browser() {
	   w= new ChromeDriver();
	}

	@Given("navigate to flipkart site")
	public void navigate_to_flipkart_site() {
	   w.get("https://www.flipkart.com/");
	   repo = new FlipKartRepo(w);
	}

	@When("search {string} in search field")
	public void search_in_search_field(String search) {
	   repo.EnterSearch(search);
	}

	@When("submit the data")
	public void submit_the_data() {
		repo.submit();
	    
	}

	@Then("validated mobile has been search by checking pagetitle")
	public void validated_mobile_has_been_search_by_checking_pagetitle() {
	   Assert.assertEquals("Mobile -Buy products Online at Best Price in India -All Categories|Flipkart.com",w.getTitle());
	   
	   //Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com
	}

	@Then("close chrome browser.")
	public void close_chrome_browser() {
	   w.quit();
	}

	@When("click on first product")
	public void click_on_first_product() {
	    repo.Product();
	}

	@Then("validated add to cart button in product pagetitle")
	public void validated_add_to_cart_button_in_product_pagetitle() {
	    repo.windowHandle();
	    Assert.assertEquals(repo.addToCartText(), "ADD TO CART");
	}



}
