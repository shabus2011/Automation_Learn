package com.KeyWordDrivenFrameWork;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra {

	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		
		RepoOfMyntra repo = new RepoOfMyntra(w);
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\myntraTest.xlsx");
		
		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet = work.getSheet("Sheet1");
		for(int i = 1;i<=7;i++)
		{
			XSSFRow row = sheet.getRow(i);
			XSSFCell testStep = row.getCell(0);
			switch(testStep.toString())
			{
			case "Navigate to myntra.com":
				repo.NavigateUrl("https://www.myntra.com/");
				break;
				
			case "Search a product":
				Thread.sleep(2000);
				repo.EnterSearchData("watch");
				break;
				
			case "Select a product":
				Thread.sleep(2000);
				repo.SelectProduct();
				repo.WindowHandle();
				break;
				
			case "Select a size":
				Thread.sleep(2000);
				repo.EnterSize("40");
				break;
				
			case "Click on Add to Bag":
				Thread.sleep(2000);
				repo.AddToBag();
				break;
				
			case "Click on Go to Bag":
				Thread.sleep(2000);
				repo.GoToBag();
				break;
				
			case "Click on Place order":
				Thread.sleep(2000);
				repo.PlaceOrder();
				break;
				
			default:
				System.out.println("Incorrect test step :"+ testStep.toString());
				break;
			}
		}
		

	}

}
