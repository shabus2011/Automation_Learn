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

public class AddProductExample {

	public static void main(String[] args) throws Exception {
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
			//XSSFCell search1=row.getCell(1);
		//	System.out.println("Search1:" +search1);

			w.findElement(By.name("select-locality")).sendKeys(search.toString(),Keys.ENTER);
			Thread.sleep(2000);
			w.findElement(By.xpath("/html/body/div[1]/div/div/div[1]/header/div[2]/div[2]/div/div/div[2]/div/div/div[1]/div[2]/div[1]")).click();

			Thread.sleep(2000);
			/*
			 * w.findElement(By.xpath(
			 * "/html/body/div[1]/div/div/div[1]/header/div[2]/a/div[2]/div/div[7]")).click(
			 * ); Thread.sleep(2000); w.findElement(By.
			 * cssSelector("input[placeholder=\"Search for atta dal and more\"]")).sendKeys(
			 * search1.toString(),Keys.ENTER); */

			w.manage().window().maximize();
			Thread.sleep(2000);
			Actions act = new Actions(w);
			WebElement searchProduct =  w.findElement(By.cssSelector("img[alt=\"5 - Snacks & Munchies \"]"));     //Snacks
			act.moveToElement(searchProduct).click().perform();

			Thread.sleep(2000);


			String addProduct= w.findElement(By.xpath("//*[@id=\"67372\"]/div[2]/div[2]/div[1]/div[1]/div")).getText();  // Kurkure
			System.out.println("ProductText:"+addProduct);
			w.findElement(By.xpath("//*[@id=\"67372\"]/div[2]/div[2]/div[1]/div[1]/div")).click();	   //click on kurkure product
			Thread.sleep(2000);
			w.findElement(By.xpath("//*[@id=\"app\"]/div/div/div[3]/div/div[1]/div/div[1]/div[2]/div[2]/div[10]/div/div/div[2]/div")).click();  //Add product
			Thread.sleep(2000);
			w.findElement(By.xpath("//*[@id=\"app\"]/div/div/div[1]/header/div[3]/div[2]/div/div[1]")).click();   //click on cart
			Thread.sleep(2000);

			String cartProduct =w.findElement(By.xpath("/html/body/div[4]/div/div/div/div/div/div[2]/div[2]/div/div/div/div[2]/div[1]")).getText();  //get the text of cart
			System.out.println("Text is :"+cartProduct);
			
			if(addProduct.equals(cartProduct))
			{
				
				System.out.println("Product is successfully added in the cart");
			}
			else
			{
				System.out.println("Wrong product is been added ");
			}
			//w.findElement(By.name("select-locality")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
		}


	}

}
