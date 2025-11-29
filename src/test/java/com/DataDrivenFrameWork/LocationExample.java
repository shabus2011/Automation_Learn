package com.DataDrivenFrameWork;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocationExample {

	public static void main(String[] args) throws Exception {
		
		WebDriver w = new ChromeDriver();
		w.get("https://blinkit.com/");
		FileInputStream fis = new FileInputStream("C:\\Shabs_Selenium\\Location.xlsx");
		
		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet searchSheet = work.getSheet("Sheet1");
		for(int i=1;i<=5;i++)
		{
			XSSFRow row =searchSheet.getRow(i);
			XSSFCell search = row.getCell(0);

			w.findElement(By.name("select-locality")).sendKeys(search.toString(),Keys.ENTER);
			Thread.sleep(2000);
			w.findElement(By.name("select-locality")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
		}

	}

}
