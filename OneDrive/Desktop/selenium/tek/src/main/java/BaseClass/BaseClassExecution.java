package BaseClass;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.vtiger.Listeners.UtilityClassObject;

import object_repository_OPM.HomePage;
import object_repository_OPM.LoginPage;
import utility.ExcelUtility;
import utility.FileUtility;
import utility.JavaUtility;
import utility.WebDriverUtility;



public class BaseClassExecution {
		
		public FileUtility futil=new FileUtility();
		public ExcelUtility eutil=new ExcelUtility();
		public JavaUtility jutil=new JavaUtility();
		public WebDriverUtility wutil=new WebDriverUtility();
		public WebDriver driver = null;

		@BeforeSuite(groups = {"SmokeTest","regretionTest"})
		public void confiBS() {
			System.out.println("----conntect to database, report config---");
			  
		}
		
		//@Parameters("BROWSER")
		@BeforeClass(groups = {"SmokeTest","regretionTest"})
		public void configBC() throws Throwable {
			System.out.println("Luanch the browser");
		//String browser = BROWSER;
	     	String browser =futil.getDatafromPropertiesFile("browser");
			 String url = futil.getDatafromPropertiesFile("url");

			 	
			if (browser.contains("chrome")) {
				driver = new ChromeDriver();
				driver = new ChromeDriver();

			} else if (browser.contains("edge")) {
				driver = new EdgeDriver();
			} else if (browser.contains("safari")) {
				driver = new SafariDriver();
			} else {
				driver = new ChromeDriver();
			}
			
			UtilityClassObject.setDriver(driver);

         driver.get(url);



System.out.println("..............launched and navigate to app.......");
		}
	
		
		@BeforeMethod(groups = {"SmokeTest","regretionTest"})
		public void configBm() throws Throwable {
			 LoginPage lo=new LoginPage(driver);
			 String username = futil.getDatafromPropertiesFile("username");
			 String password = futil.getDatafromPropertiesFile("password");
			 lo.LoginPage(username, password);
		}
		
		@AfterMethod (groups = {"SmokeTest","regretionTest"})
		public void confiBM() {
			System.out.println("----logout----");  
			HomePage hp=new HomePage(driver);
			hp.logout();
		}
		
		@AfterClass(groups = {"SmokeTest","regretionTest"})
		public void confiAM() {
	 		System.out.println("----browser close----");  
	 		driver.quit();
		
		}
		
		@AfterSuite	(groups = {"SmokeTest","regretionTest"})
		public void confiAS() {
			System.out.println("----conntect to database, report config---");
			  
		}
		
		
		
	}


