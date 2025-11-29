package com.HybridDrivenFrameWork;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.PageObjectModel.FlipKartRepo;

public class FlipkartExecutor {

	public static void main(String[] args) throws Exception {


		FileInputStream fis = new FileInputStream("./src\\test\\resources\\flipkart_HybridFinal.xlsx");
		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet = work.getSheet("Sheet1");
		for(int i=1;i<=6;i++)
		{
			XSSFRow row = sheet.getRow(i);
			String[] testData = new String[1];
			testData[0]="";
			try
			{
				XSSFCell testDatas= row.getCell(2);
				if(testDatas!=null)
				{
					testData =testDatas.toString().split(",");
				}

			}catch(Exception e)
			{
				
			}
			int j=0;
			do
			{
				String td =testData[j];
				XSSFCell testSteps = row.getCell(1);
				String []testStep = testSteps.toString().split("[0-9]");

				WebDriver w = null;
				FlipKartRepo r = null;

				for(String ts: testStep)
				{
					if(ts.trim().equalsIgnoreCase("launch a browser"))
					{
						w= new ChromeDriver();
						r= new FlipKartRepo(w);
						r.maximize();
					}else if(ts.trim().equalsIgnoreCase("navigate to flipkart.com"))
					{
						r.get("https://www.flipkart.com/");
					}else if(ts.trim().equalsIgnoreCase("submit data to search"))
					{
						r.EnterSearch(td);
					}else if(ts.trim().equalsIgnoreCase("click the first product"))
					{
						r.Product();
						r.windowHandle();
					}else if(ts.trim().equalsIgnoreCase("submit AC to search field"))
					{
						r.EnterSearch("AC");
					}else if(ts.trim().equalsIgnoreCase("enter a pincode"))
					{
						Thread.sleep(2000);
						r.pinCode(td);
					}else if(ts.trim().equalsIgnoreCase("click on check button"))
					{
						Thread.sleep(2000);
						r.check();
					}else if(ts.trim().equalsIgnoreCase("click on buy now button"))
					{
						Thread.sleep(2000);
						r.buyNow();
						Thread.sleep(2000);
					}else if(ts.trim().equalsIgnoreCase("click on Add to Cart button"))
					{
						Thread.sleep(2000);
						r.addToCart();
					}else if(ts.trim().equalsIgnoreCase("click on view cart logo"))
					{
						Thread.sleep(2000);
						r.viewCart();
					}else if(ts.trim().equalsIgnoreCase("close the browser"))
					{
						Thread.sleep(2000);
						r.quit();
					}



				}

j++;

			}while(j<testData.length);




		}



	}

}
