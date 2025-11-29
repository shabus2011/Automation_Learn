package com.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipKartDB {

	public static void main(String[] args) throws Exception {
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/flipkartselenium", "root", "Mysql@123");
		Statement stmt = con.createStatement();
		ResultSet rs = stmt.executeQuery("Select * from product");
		
		while (rs.next()) {
			
			WebDriver w = new ChromeDriver();
			w.get("https://www.flipkart.com/");
			w.findElement(By.name("q")).sendKeys(rs.getString("productName"),Keys.ENTER);
		Thread.sleep(2000);
		w.quit();
			
			
		}
		
		
		

	}

}
