package com.comcast.crm.organisation;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.BaseClassExecution;
import object_repository_OPM.CreatingNewOrganizationPage;
import object_repository_OPM.HomePage;
import object_repository_OPM.OrganizationsPage;
public class CreateOrginazationWithIndustriesTest extends BaseClassExecution {

	@Test(groups = "regretionTest")
	public void orgtest() throws Throwable {
		System.out.println("org test started......");

		// Read the Test Data from the excel file
		String orgname = eutil.getDataFromExcelFile("Sheet1", 1, 2) + jutil.getRandomNumber();
		String industry = eutil.getDataFromExcelFile("Sheet1", 1, 3);
		System.out.println(industry);

		String p = eutil.getDataFromExcelFile("Sheet1", 2, 3);
		System.out.println(p);


		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
System.out.println("org clicked......");
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage norg = new CreatingNewOrganizationPage(driver);
		norg.getOrgName().sendKeys(orgname);
		System.out.println("org name created......");


		WebElement drop = norg.getIndustryDeopdown();
		Select sel=new Select(drop);
		sel.selectByValue(industry);
		//wutil.select(drop, industry);
		System.out.println("org industry clicked......");


		WebElement drop2 = norg.getTypedrop();
		wutil.select(drop2, p);
		System.out.println("org type clicked......");


		norg.getSavebtn().click();
		System.out.println("org save clicked......");

Thread.sleep(4000);
		// verify expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		
		if (headerinfo.contains(orgname)) {
			System.out.println(orgname + "is created  -PASS");
		} else {
			System.out.println(orgname + "is Not created  -FAIL");
			Assert.fail();
		}
//		Assert.assertEquals(headerinfo, orgname);
		System.out.println("org checked......");
Thread.sleep(4000);

		// Verify the header org name is as expected
		String expextedOrgName = driver.findElement(By.xpath("//span[@id='dtlview_Organization Name']")).getText();
		System.out.println("org name checked......");


//		if (expextedOrgName.equals(orgname)) {
//			System.out.println(orgname + "is created  -PASS");
//		} else {
//			System.out.println(orgname + "is Not created  -FAIL");
		Assert.assertEquals(expextedOrgName, orgname);
//		}
	}
}