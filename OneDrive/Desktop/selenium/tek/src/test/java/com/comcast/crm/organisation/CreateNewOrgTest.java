package com.comcast.crm.organisation;


	import java.io.IOException;

	import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
	import org.testng.annotations.Listeners;
	import org.testng.annotations.Test;

import BaseClass.BaseClassExecution;
import object_repository_OPM.CreatingNewOrganizationPage;
import object_repository_OPM.HomePage;
import object_repository_OPM.OrganizationInfoPage;
import object_repository_OPM.OrganizationsPage;

			//@Listeners(com.vtiger.Listeners.Listeners.class)//packagename .classname
	public class CreateNewOrgTest extends BaseClassExecution{
		@Test(groups = "regretionTest")
		public void createcontestwithorg() throws Throwable {
			
			
	//...........Testcase-1 Create organisation page........................
			
			
			// Read the Test Data from the excel file
			String lastName = eutil.getDataFromExcelFile("Sheet1", 1, 2) + jutil.getRandomNumber();
			String orgname = eutil.getDataFromExcelFile("Sheet1", 1, 2) + jutil.getRandomNumber();
			String searchIn = eutil.getDataFromExcelFile("Sheet1", 1, 2);

			HomePage hp = new HomePage(driver);
			hp.getOrgLink().click();

			OrganizationsPage op = new OrganizationsPage(driver);
			op.getCreateNewOrgBtn().click();
			

			CreatingNewOrganizationPage norg = new CreatingNewOrganizationPage(driver);
			norg.getOrgName().sendKeys(orgname);

			norg.getSavebtn().click();
			
			OrganizationInfoPage orgInfo=new OrganizationInfoPage(driver);
			Thread.sleep(2000);
			String headerinfo = orgInfo.getHeader().getText();
			
			// verify expected result
			Assert.assertTrue(headerinfo.contains(orgname));
			
			// .........................testcase 2- delete org.............
			
		}
		@Test
			public void deleteOrg() throws IOException, InterruptedException {
				
			String orgname = eutil.getDataFromExcelFile("Sheet1", 1, 2) + jutil.getRandomNumber();

			HomePage hp = new HomePage(driver);
			hp.getOrgLink().click();

			OrganizationsPage op = new OrganizationsPage(driver);
			wutil.select(op.getSearchDD(),"Organization Name" );
			op.getSearchbar().click();
		
			op.getSearchbar().sendKeys(orgname);
			
			Thread.sleep(3000);
			op.getSearchbar().click();
		
		
			op.getdeleteOrg().click();
			wutil.switchToAlertAndaccept(driver);
			//System.out.println("done");
		
			}	
			
			
			
			}
