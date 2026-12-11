package com.comcast.crm.contacttest;

	import java.time.Duration;
	import java.util.Set;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.safari.SafariDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	import org.testng.asserts.SoftAssert;

import BaseClass.BaseClassExecution;
import object_repository_OPM.ContactPage;
import object_repository_OPM.ContactPopupPage;
import object_repository_OPM.CreatNewContactPage;
import object_repository_OPM.HomePage;

	

	public class CreateContactTest extends BaseClassExecution {
		
		@Test(groups = "SmokeTest")
			public void createcontest() throws Throwable {

				// Read the Test Data from the excel file
				String lastName = eutil.getDataFromExcelFile("Sheet1", 1, 2) + jutil.getRandomNumber();
				
				HomePage hp=new HomePage(driver);
				hp.getContactLink().click();
				
				ContactPage cp= new ContactPage(driver);
				cp.getCreateNewContactBtn().click();

				CreatNewContactPage ncp= new CreatNewContactPage(driver); 
				ncp.getLastName().sendKeys(lastName);
				ncp.getSavebtn().click(); 
				 

				// verify expected result
				//String actualHeader = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				String actualHeader = cp.getAutualHeader().getText();
				boolean status = actualHeader.contains(lastName); 
				Assert.assertEquals(status, true);

				// Verify the header org name is as expected
				//String expextedOrgName = driver.findElement(By.id("dtlview_Last Name")).getText();
				String expextedOrgName = cp.getExpectedOrName().getText();
				SoftAssert softass=new SoftAssert();
				softass.assertEquals(expextedOrgName, lastName);

				 
			}
				
	}


			

	
