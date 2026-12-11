package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClass.BaseClassExecution;
import object_repository_OPM.ContactPage;
import object_repository_OPM.CreatNewContactPage;
import object_repository_OPM.HomePage;
import object_repository_OPM.LoginPage;
import utility.JavaUtility;


@Listeners(com.vtiger.Listeners.Listeners.class)
public class CreateContactWithSupportDateTest extends BaseClassExecution {
	@Test
	public void supportDate() throws Throwable {
		// Step 1: Read data from Properties file

		// Step 2: Read data from Excel file

		String LastName = eutil.getDataFromExcelFile("Sheet1", 1, 2);

		// Step 3: Launch browser

		// Step 5: Navigate to Contact module

		HomePage Hp = new HomePage(driver);
		Hp.getContactLink().click();
		// Step 6: Click on Create Contact button

		ContactPage CP = new ContactPage(driver);
		CP.getCreateNewContactBtn().click();
		// Step 7: Generate Support Start Date and End Date

		JavaUtility jutil = new JavaUtility();

		// SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");

		String StartDate = jutil.getsystemDateYYYYDDMM();
		String EndDate = jutil.getRequiredDateYYYYDDMM(30);

		
		// Step 8: Enter Contact details

		CreatNewContactPage cncp = new CreatNewContactPage(driver);
		cncp.createcontact(LastName, StartDate, EndDate);

		// Step 10: Verify Support Start Date

		String Sdate = driver.findElement(By.id("dtlview_Support Start Date")).getText();

		if (Sdate.equals(StartDate)) {
			System.out.println(StartDate + " is Created == PASS");
		} else {
			System.out.println(StartDate + " is Created == FAIL");
		}

		// Step 11: Verify Support End Date

		String Edate = driver.findElement(By.id("dtlview_Support End Date")).getText();
		if (Edate.equals(EndDate)) {
			System.out.println(EndDate + " is Created == PASS");
		} else {
			System.out.println(EndDate + " is Created == FAIL");
		}

	
	}
}