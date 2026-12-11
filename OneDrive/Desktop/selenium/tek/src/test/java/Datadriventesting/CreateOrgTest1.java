
package Datadriventesting;

import java.io.FileInputStream;
import java.io.FileReader;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrgTest1 {
@Test
    public static void main(String[] args) throws Throwable {
	
	
	JSONParser parser=new JSONParser();
	Object obj=parser.parse(new FileReader("./src/test/resources/ExcelFile/commondata.json"));
	
	JSONObject map=(JSONObject)obj;
	

        

        String Browser = map.get("browser").toString();
        String URL = map.get("url").toString();
        String UN = map.get("username").toString();
        String PW =   map.get("password").toString();               
         //generate a random number
         Random random=new Random();
         int randomInt=random.nextInt(50);
         
         
        //read test script data from excel file
         FileInputStream fis1= new FileInputStream("./src/test/resources/ExcelFile/Book1.xlsx");
         Workbook wb=WorkbookFactory.create(fis1);
         Sheet sh=wb.getSheet("Sheet1");
         Row row=sh.getRow(1);
         String orgName=row.getCell(2).toString()+randomInt;
         wb.close();
         
         
        WebDriver driver = null;

        if (Browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if (Browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else {
            driver = new EdgeDriver();
        }

        driver.manage().timeouts() .implicitlyWait(Duration.ofSeconds(40));

        driver.manage().window().maximize();

        driver.get(URL);
       //login**************
        driver.findElement(By.name("user_name")).sendKeys(UN);

        driver.findElement(By.name("user_password")).sendKeys(PW);

        driver.findElement(By.id("submitButton")).click();
        //click on organization*************
        driver.findElement(By.linkText("Organizations")).click();
        //creating organization ********
        driver.findElement(By.xpath("//img[@title=\'Create Organization...\']")).click();
        //entering new organization details
        driver.findElement(By.name("accountname")).sendKeys("facebook");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@title=\'Save [Alt+S]\']")).click();
       Thread.sleep(2000);
        //driver.quit();
    }
}
