package com.DataDrivenFrameWork;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {

	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.manage().window().maximize();
		w.get("https://www.flipkart.com/");
		//xlsx --- > xssf   , xls --> hssf

		//workbook -- > sheet --> row --> column(cell)

		FileInputStream fis = new FileInputStream("C:\\Shabs_Selenium\\SearchData.xlsx");

		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet searchSheet = work.getSheet("Sheet1");
		for(int i=1;i<=5;i++)
		{
			XSSFRow row =searchSheet.getRow(i);
			XSSFCell search = row.getCell(0);

			w.findElement(By.name("q")).sendKeys(search.toString(),Keys.ENTER);
			Thread.sleep(2000);
			
			try
			{
				Thread.sleep(1000);
				w.findElement(By.className("CGtC98")).click();    // taken anchor class 

			}catch(Exception e)
			{
				try {
					Thread.sleep(1000);
					w.findElement(By.className("rPDeLR")).click();  
					
				} catch (Exception e2) {
					Thread.sleep(1000);
					w.findElement(By.className("VJA3rP")).click();  				}
			}
			
			String mainwindow = w.getWindowHandle();
			Set<String>multiwindow = w.getWindowHandles();
			for(String multi:multiwindow)
			{
				if(!multi.equals(mainwindow))
				{w.switchTo().window(multi);
				Thread.sleep(2000);
				
				Actions act = new Actions(w); // try using action if unable to find the find the element 
				
		WebElement addToCart =	w.findElement(By.cssSelector("button[class=\"QqFHMw vslbG+ In9uk2\"]"));
		act.moveToElement(addToCart).click().perform();
				
				}
			}
			Thread.sleep(2000);
			w.close();
			w.switchTo().window(mainwindow);
			Thread.sleep(2000);
			w.findElement(By.name("q")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
			

		}


	}

}
