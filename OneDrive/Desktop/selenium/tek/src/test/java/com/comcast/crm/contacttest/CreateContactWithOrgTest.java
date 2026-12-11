package com.comcast.crm.contacttest;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.BaseClassExecution;
import object_repository_OPM.ContactPage;
import object_repository_OPM.ContactPopupPage;
import object_repository_OPM.CreatNewContactPage;
import object_repository_OPM.CreatingNewOrganizationPage;
import object_repository_OPM.HomePage;
import object_repository_OPM.OrganizationInfoPage;
import object_repository_OPM.OrganizationsPage;

public class CreateContactWithOrgTest extends BaseClassExecution{
	@Test(groups = "regretionTest")
	public void createcontestwithorg() throws Throwable {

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

		// verify expected result
		OrganizationInfoPage orgInfo=new OrganizationInfoPage(driver);
		Thread.sleep(2000);
		String headerinfo = orgInfo.getHeader().getText();
		
		// verify expected result
		Assert.assertTrue(headerinfo.contains(orgname));
		//1 createv org

		Thread.sleep(2000);
		hp.getContactLink().click();

		ContactPage cp = new ContactPage(driver);
		cp.getCreateNewContactBtn().click();

		CreatNewContactPage ncp = new CreatNewContactPage(driver);
		ncp.getLastName().sendKeys(lastName);

		ncp.getSelectOrg().click();

		String currentwin = driver.getWindowHandle();
		Set<String> winIds = driver.getWindowHandles();

		for (String win : winIds) {

			if (!win.equals(currentwin)) {
				driver.switchTo().window(win);
				System.out.println("switch to pass");
				break;
 
			}
		}

		ContactPopupPage conPopup = new ContactPopupPage(driver);
		conPopup.getSearchField().sendKeys(orgname);
		WebElement drop = conPopup.getSelectSearch();	
		wutil.select(drop, searchIn);
		
		
		conPopup.getSearchBtn().click();

		driver.findElement(By.xpath("//a[text()='" + orgname + "']"));

		driver.switchTo().window(currentwin);

		ncp.getSavebtn().click();

	}
	

	}