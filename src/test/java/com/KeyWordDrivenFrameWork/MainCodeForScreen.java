package com.KeyWordDrivenFrameWork;

import org.openqa.selenium.WebDriver;

public class MainCodeForScreen {
	
	WebDriver w;
	public MainCodeForScreen(WebDriver w)
	{
		
		this.w=w;
	}
	public void navigateUrl(String url)
	{
		w.get(url);
	}
	public void maximizeWindow()
	{
		w.manage().window().maximize();
	}
	public void close()
	{
		w.quit();
	}

}
