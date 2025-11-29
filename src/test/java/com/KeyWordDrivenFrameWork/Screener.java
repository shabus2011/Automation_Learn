package com.KeyWordDrivenFrameWork;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screener {

	public static void main(String[] args) throws Exception {
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\screener.xlsx");

		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet= work.getSheet("Sheet1");
		for(int i =1;i<=2;i++)
		{
			XSSFRow row = sheet.getRow(i);
			XSSFCell testStep = row.getCell(6);
			WebDriver w= null;
			RepoOfScreener repo = null;
			String ts= testStep.toString();
			String [] arr= ts.split("[0-9]");
			for(String a: arr)
			{
				//System.out.println(a);

				if(a.contains("Launch a Chrome Browser"))
				{
					w = new ChromeDriver();
					repo= new RepoOfScreener(w);

				}else if (a.contains("Navigate to Screener")) {
					w.get("https://www.screener.in/home/");
					Thread.sleep(2000);
				}else if (a.contains("Enter Data on Search")) {
					repo.enterSearchData("TCS");
					Thread.sleep(2000);
				}
				else if (a.contains("Click on Follow")) {
					repo.follow();
					Thread.sleep(2000);

				}else if (a.contains("Close the browser")) {
					repo.close();

				}else {
					System.out.println("Test Step missing are:"+a);
				}

			}

		}





	}

}
