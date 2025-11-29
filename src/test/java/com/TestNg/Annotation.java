package com.TestNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation {
	
	@BeforeSuite
	public void Bsuite()
	{
		System.out.println("This is an Before Suite");
		
	}
	@BeforeTest
	public void BTest()
	{
		System.out.println("This is an Before Test");
	}
	
	@BeforeClass
	public void BClass()
	{
		System.out.println("This is an Before class");
	}
	
	@BeforeMethod
	public void BMethod()
	{
		System.out.println("This is an Before method");
	}
	
	@Test
	
	public void test1() {
		System.out.println("This is 1st test conditon");
	}
	
	@Test
	public  void test2()
	{
		System.out.println("Thsi is 2nd test condition");
	}
	
	@AfterSuite
	public void Asuite()
	{
		System.out.println("This is an After Suite");
		
	}
	@AfterTest
	public void ATest()
	{
		System.out.println("This is an After Test");
	}
	
	@AfterClass
	public void AClass()
	{
		System.out.println("This is an After class");
	}
	
	@AfterMethod
	public void AMethod()
	{
		System.out.println("This is an After method");
	}
	
	
	

}
