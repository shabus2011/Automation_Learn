package com.DataDrivenFrameWork;

import java.io.FileInputStream;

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

public class AddProductUsingExcel {

	public static void main(String[] args) throws Exception{
		WebDriver w = new ChromeDriver();
		w.get("https://blinkit.com/");
		FileInputStream fis = new FileInputStream("C:\\Shabs_Selenium\\AddProduct.xlsx");

		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet searchSheet = work.getSheet("Sheet1");
		int rowLength = searchSheet.getLastRowNum();
		System.out.println("Row Length --"+rowLength);
		for(int i=1;i<=rowLength;i++)
		{
			XSSFRow row =searchSheet.getRow(i);
			XSSFCell search = row.getCell(0);
			XSSFCell search1=row.getCell(1);
			System.out.println("Search1:" +search1);

			w.findElement(By.name("select-locality")).sendKeys(search.toString(),Keys.ENTER);
			Thread.sleep(2000);
			w.findElement(By.xpath("/html/body/div[1]/div/div/div[1]/header/div[2]/div[2]/div/div/div[2]/div/div/div[1]/div[2]/div[1]")).click();

			Thread.sleep(2000);
			
			w.findElement(By.cssSelector("div[class=\"SearchBar__AnimationWrapper-sc-16lps2d-1 iJnYYS\"]")).click();
			Thread.sleep(2000);
			w.findElement(By.cssSelector("input[placeholder=\"Search for atta dal and more\"]")).sendKeys(search1.toString(),Keys.ENTER);
			
			Thread.sleep(2000);
			w.findElement(By.cssSelector("div[class=\"tw-text-300 tw-font-semibold tw-line-clamp-2\"]")).click();
			Thread.sleep(2000);
			w.findElement(By.cssSelector("div[class=\"tw-rounded-md tw-font-okra tw-flex tw-justify-center tw-items-center tw-relative tw-text-400 tw-p-2.5 tw-min-w-[120px] tw-h-[45px] tw-font-bold tw-text-white-100\"]")).click();
			Thread.sleep(2000);
			w.findElement(By.cssSelector("div[class=\"CartButton__CartIcon-sc-1fuy2nj-6 iyUoPU\"]")).click();
			
			
			


	}

	}
}
