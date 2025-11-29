package com.KeyWordDrivenFrameWork;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class MainCodeForMyntra {
	
	WebDriver w;
	String main;
	public MainCodeForMyntra(WebDriver w)
	{
		this.w = w;
	}
	public void NavigateUrl(String url)
	{
		w.get(url);
	}
	public void windowMaximize()
	{
		w.manage().window().maximize();
	}
	public void WindowHandle()
	{
		String main =w.getWindowHandle();
		this.main=main;
		Set<String> multi= w.getWindowHandles();
		for(String m:multi)
		{
			if(!m.equals(main))
			{
				w.switchTo().window(m);
			}
		}
		
	}
	public void closeWindow()
	{
		w.close();
	}
	
	public void SwitchToParentWindow()
	{
		w.switchTo().window(main);
	}
	public void Quit()
	{
		w.quit();
	}

}
