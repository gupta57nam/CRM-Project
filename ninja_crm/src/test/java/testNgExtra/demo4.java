package testNgExtra;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class demo4 {
	@BeforeSuite
	public void beforesuite() {
	    System.out.println("This is beforesuite");
		
		}
	@BeforeTest
	   public void beforetest() {
		System.out.println("This is beforetest");  
	   }
	@BeforeClass
	public void beforeClass() {
		System.out.println("Opening the browser");
		
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Login to CRM");
	}
	@Test
	public void testCampaign() {
		System.out.println("Create campaign successfully");
			}
	@Test
	public void testContacts() {
		System.out.println("Create contacts Successfully");
	}
	@Test
	public void testleads() {
		System.out.println("Create Leads Successfully");
	}
	@Test
	public void opportunities() {
		System.out.println("Creates Opportunities Successfully");
		
	}
	
	@AfterMethod
	public void afterMethods() {
		System.out.println("Logout to Crm");	
	}
	@AfterClass
	public void afterClass() {
		System.out.println("closing the browser");
		
	}
	@AfterTest
	public void afterTest() {
		System.out.println("This is after test");
		
	}
	@AfterSuite
	public void aftersuite() {
		System.out.println("this is after suite");
		
	}
}