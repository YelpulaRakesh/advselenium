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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrginazationTest
{
    public static void main(String[] args) throws IOException
    {

        FileInputStream Fil = new FileInputStream(
            "./src/test/resources/note.properties");
        Properties pObj = new Properties();
        pObj.load(Fil);
        Fil.close();
        String Browser = pObj.getProperty("browser");
        String url = pObj.getProperty("url");
        String UN = pObj.getProperty("username");
        String PW = pObj.getProperty("password");

        Random random = new Random();
        int randomint = random.nextInt(9999);

        FileInputStream Fils = new FileInputStream(
            "./src/test/resources/ExcelFile/Book1.xlsx");
        Workbook wb = WorkbookFactory.create(Fils);
        org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet("Sheet1");
        Row row = sh.getRow(1);
        String orgName = row.getCell(3).toString() + randomint;
        wb.close();
        Fils.close();

        WebDriver driver = null;

        if (Browser.equals("chrome"))
        {
            driver = new ChromeDriver();
        }
        else if (Browser.equals("Firefox"))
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
        driver.get(url);
        driver.findElement(By.name("user_name")).sendKeys(UN);
        driver.findElement(By.name("user_password")).sendKeys(PW);
        driver.findElement(By.id("submitButton")).click();
        driver.findElement(By.linkText("Organizations")).click();
        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

        driver.findElement(By.name("accountname")).sendKeys(orgName);

        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        WebElement headerInfo = driver.findElement(
            By.xpath("//span[@class='dvHeaderText']"));

        String headerText = headerInfo.getText();

        if (headerText.equals(orgName))
        {
            System.out.println(orgName + " is Created == PASS");
        }
        else
        {
            System.out.println(orgName + " is Created == FAIL");
        }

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
    }
}