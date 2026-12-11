package BaseClass;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import object_repository_OPM.HomePage;
import object_repository_OPM.LoginPage;
import utility.DataBaseUtility;
import utility.FileUtility;

public class BaseClassUtility {
	DataBaseUtility dbu=new DataBaseUtility();
	FileUtility fu=new FileUtility();
	WebDriver driver=null;
	
	
@BeforeSuite
public void configBS() throws SQLException {
	System.out.println("data base connectipon");
	dbu.getDbConnection();
}

@BeforeClass
public void configBC() throws IOException {
	System.out.println("launch the browser");
	String Browser=fu.getDatafromPropertiesFile("Browser");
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
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.manage().window().maximize();
}
@BeforeMethod
public void configBM() throws IOException {
	System.out.println("login");
	 String URL=fu.getDatafromPropertiesFile("url");
	 String UN=fu.getDatafromPropertiesFile("username");
	 String PSW=fu.getDatafromPropertiesFile("password");
	 LoginPage lp=new LoginPage(driver);
	 lp.loginTo(URL, UN, PSW);
}

@AfterMethod
public void configAM() {
	System.out.println("logout");
	HomePage HP=new HomePage(driver);
	HP.logout();
}
@AfterClass
public void configAC() {
	System.out.println("close the browser");
	driver.quit();
}
@AfterSuite
public void configAS() throws SQLException {
	System.out.println("disconnect the data base");
	dbu.closeDbConnection();
}

}
