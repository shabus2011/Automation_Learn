package com.HybridDrivenFrameWork;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.KeyWordDrivenFrameWork.RepoOfScreener;

public class ScreenerHybrid {

	public static void main(String[] args) throws Exception {

		//FileInputStream fis = new FileInputStream("./src\\test\\resources\\screener.xlsx");

		//FileInputStream fis = new FileInputStream("./src\\test\\resources\\screener.xlsx");

		FileInputStream fis = new FileInputStream("./src/test/resources/screener.xlsx");
		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet = work.getSheet("Sheet1");
		for(int i=1;i<=2;i++)
		{
			WebDriver w = null;
			RepoOfScreener repo = null;
			XSSFRow r = sheet.getRow(i);
			XSSFCell testDatas = r.getCell(5);
			String []testData = testDatas.toString().split(",");
			for(String data:testData)
			{
				XSSFCell testSteps =r.getCell(6);
				String []testStep = testSteps.toString().split("[0-9]");
				for (String step : testStep) {
					if(step.contains("Launch a Chrome Browser"))
					{
						w = new ChromeDriver();
						repo= new RepoOfScreener(w);

					}else if (step.contains("Navigate to Screener")) {
						w.get("https://www.screener.in/home/");
						Thread.sleep(2000);
					}else if (step.contains("Enter Data on Search")) {
						repo.enterSearchData(data);
						Thread.sleep(2000);
					}
					else if (step.contains("Click on Follow")) {
						repo.follow();
						Thread.sleep(2000);

					}else if (step.contains("Close the browser")) {
						repo.close();

					}else {
						System.out.println("Test Step missing are:"+step);
					}

				}

			}


		}






	}

}
