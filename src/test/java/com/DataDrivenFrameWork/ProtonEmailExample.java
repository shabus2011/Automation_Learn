package com.DataDrivenFrameWork;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProtonEmailExample {

	public static void main(String[] args) throws Exception {
		
		WebDriver w = new ChromeDriver();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		w.get("https://account.proton.me/mail");
		//xlsx --- > xssf   , xls --> hssf

		//workbook -- > sheet --> row --> column(cell)

		FileInputStream fis = new FileInputStream("C:\\Shabs_Selenium\\ProtonEmail.xlsx");

		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet = work.getSheet("Sheet1");
		
		for(int i=1;i<=2;i++)
		{
			XSSFRow row = sheet.getRow(i);
			XSSFCell emailAndUsername =  row.getCell(0);
		XSSFCell password = sheet.getRow(1).getCell(1);
		//	XSSFCell password =row.getCell(1);
			Thread.sleep(2000);
			w.findElement(By.id("username")).sendKeys(emailAndUsername.toString());
			Thread.sleep(2000);
			w.findElement(By.id("password")).sendKeys(password.toString());
			Thread.sleep(2000);
			w.findElement(By.cssSelector("button[class=\"button w-full button-large button-solid-norm mt-6\"]")).click();
			Thread.sleep(2000);
			w.findElement(By.cssSelector("button[data-testid=\"heading:userdropdown\"]")).click();
			Thread.sleep(2000);
			w.findElement(By.cssSelector("button[data-testid=\"userdropdown:button:logout\"]")).click();
			
			
		}
		Thread.sleep(2000);
		w.quit();
	}

}
