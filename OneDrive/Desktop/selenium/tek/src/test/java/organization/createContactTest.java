package organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import BaseClass.BaseClassExecution;
import object_repository_OPM.LoginPage;
import utility.ExcelUtility;

public class createContactTest extends BaseClassExecution {
//	Create contact 


	
		@Test
			  public void creatcontact() throws EncryptedDocumentException, IOException {
	

			        FileInputStream Fil = new FileInputStream(
			            "./src/test/resources/note.properties");
				
			        
					String LastName = eutil.getDataFromExcelFile("Sheet1", 1, 2) + jutil.getRandomNumber();
			        Properties pObj = new Properties();
			        pObj.load(Fil);
			        Fil.close();

			        String Browser = pObj.getProperty("browser");
			        String url = pObj.getProperty("url");
			        String UN = pObj.getProperty("username");
			        String PW = pObj.getProperty("password");

			      
			        // Step 2: Read data from Excel file

//			        FileInputStream Fils = new FileInputStream(
//			            "./src/test/resources/ExcelFile/Book1.xlsx");
//
//			        Workbook wb = WorkbookFactory.create(Fils);
//
//			        org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet("Sheet1");
//			        Row row = sh.getRow(1);
//
//			        String LastName = row.getCell(3).toString();
//
//			        wb.close();
//			        Fils.close();
			        
			        ExcelUtility e=new ExcelUtility();
			        e.getDataFromExcelFile("Sheet1", 1, 3);
			        // Step 3: Launch browser

//			        WebDriver driver = null;
//
//			        if (Browser.equals("chrome"))
//			        {
//			            driver = new ChromeDriver();
//			        }
//			        else if (Browser.equals("firefox"))
//			        {
//			            driver = new FirefoxDriver();
//			        }
//			        else if (Browser.equals("Edge"))
//			        {
//			            driver = new EdgeDriver();
//			        }
//			        else
//			        {
//			            throw new RuntimeException("Invalid Browser Name");
//			        }
//
//			        driver.manage().window().maximize();
//
//			        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
			        
			        
			        
			        // Step 4: Login to application

WebDriver driver = null;
					//			        driver.get(url);
//
//			        driver.findElement(By.name("user_name")).sendKeys(UN);
//			        driver.findElement(By.name("user_password")).sendKeys(PW);
//			        driver.findElement(By.id("submitButton")).click();
//
			        LoginPage la=new LoginPage(driver);
			        la.loginTo( url, UN, PW);
			        // Step 5: Navigate to Contact module

			        driver.findElement(By.linkText("Contacts")).click();

			        // Step 6: Click on Create Organization button

			        driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

			        // Step 7: Enter organization details and save

			        driver.findElement(By.name("lastname")).sendKeys(LastName);

			        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

			        // Step 8: Verify  header

			        String headerInfo = driver.findElement(
			            By.xpath("//span[@class='dvHeaderText']")).getText();

			        String headerText = headerInfo;

			        if (headerText.equals(LastName))
			        {
			            System.out.println(LastName + " is Created == PASS");
			        }
			        else
			        {
			            System.out.println(LastName + " is Created == FAIL");
			        }

			        // Step 10: Verify organization name

			        String Name = driver.findElement(
			            By.id("dtlview_Last Name")).getText();

			        if (Name.equals(LastName))
			        {
			            System.out.println(Name + " is Created == PASS");
			        }
			        else
			        {
			            System.out.println(Name + " is Created == FAIL");
			        }
			       //  driver.quit();
			}
			 
	}

