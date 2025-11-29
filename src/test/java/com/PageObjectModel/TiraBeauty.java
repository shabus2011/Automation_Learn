package com.PageObjectModel;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TiraBeauty {

	public static void main(String[] args) throws Exception{
		
		WebDriver w =new ChromeDriver();
		w.get("https://www.tirabeauty.com/");
		TiraBeautyRepo repo = new TiraBeautyRepo(w);
		repo.searchEnter("hair oil");
		Thread.sleep(2000);
		repo.searchClear();
		repo.productClick();
		String main = w.getWindowHandle();
		Set<String> multi = w.getWindowHandles();
		for(String m:multi)
		{
			if(!m.equals(main))
			{
				w.switchTo().window(m);
				Thread.sleep(2000);
				repo.addToBag();
				Thread.sleep(2000);
				repo.viewCart();
				
			}
		}
		
		
		
		
		

	}

}
