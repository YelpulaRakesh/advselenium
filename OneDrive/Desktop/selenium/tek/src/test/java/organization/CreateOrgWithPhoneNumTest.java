

//  Create Organization with Phone Number   ********************

package organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrgWithPhoneNumTest 
{
	 public static void main(String[] args) throws IOException
	    {
	        // Step 1: Read data from Properties file

	        FileInputStream Fil = new FileInputStream(
	            "./src/test/resources/note.properties");

	        Properties pObj = new Properties();
	        pObj.load(Fil);
	        Fil.close();

	        String Browser = pObj.getProperty("browser");
	        String url = pObj.getProperty("url");
	        String UN = pObj.getProperty("username");
	        String PW = pObj.getProperty("password");

	        // Step 2: Generate random number

	        Random random = new Random();
	        int randomint = random.nextInt(9999);

	        // Step 3: Read data from Excel file

	        FileInputStream Fils = new FileInputStream(
	            "./src/test/resources/ExcelFile/Book1.xlsx");

	        Workbook wb = WorkbookFactory.create(Fils);

	        org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet("Sheet1");
	        Row row = sh.getRow(1);
	        String orgName = row.getCell(2).toString() + randomint;
	        String Phno = row.getCell(2).toString();

	        wb.close();
	        Fils.close();

	        // Step 4: Launch browser

	        WebDriver driver = null;

	        if (Browser.equals("chrome"))
	        {
	            driver = new ChromeDriver();
	        }
	        else if (Browser.equals("firefox"))
	        {
	            driver = new FirefoxDriver();
	        }
	        else if (Browser.equals("Edge"))
	        {
	            driver = new EdgeDriver();
	        }
	        else
	        {
	            throw new RuntimeException("Invalid Browser Name");
	        }

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        // Step 5: Login to application

	        driver.get(url);

	        driver.findElement(By.name("user_name")).sendKeys(UN);
	        driver.findElement(By.name("user_password")).sendKeys(PW);
	        driver.findElement(By.id("submitButton")).click();

	        // Step 6: Navigate to Organization module

	        driver.findElement(By.linkText("Organizations")).click();

	        // Step 7: Click on Create Organization button

	        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

	        // Step 8: Enter organization details and save

	        driver.findElement(By.name("accountname")).sendKeys(orgName);
	        driver.findElement(By.id("otherphone")).sendKeys(Phno);
	        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

	        // Step 9: Verify organization header

	        String Phnum = driver.findElement(By.id("dtlview_Phone")).getText();;

	        String PHN = Phnum;

	        if (PHN.equals(Phnum))
	        {
	            System.out.println(PHN + " phn is  == PASS");
	        }
	        else
	        {
	            System.out.println(PHN + " is Created == FAIL");
	        }

	        // Step 10: Verify organization name

	        String actOrgName = driver.findElement(
	            By.id("dtlview_Organization Name")).getText();

	        if (actOrgName.equals(orgName))
	        {
	            System.out.println(actOrgName + " is Created == PASS");
	        }
	        else
	        {
	            System.out.println(actOrgName + " is Created == FAIL");
	        }
	        driver.quit();
	    }
}