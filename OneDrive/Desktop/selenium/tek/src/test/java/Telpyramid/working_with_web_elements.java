package Telpyramid;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.json.StaticInitializerCoercer;

public class working_with_web_elements {

	public static void main(String[] args) throws InterruptedException {
		
		//creating an object chrome driver class
//		ChromeDriver driver=new ChromeDriver();
		
		//create an object of firefox browser
//		FirefoxDriver driver1=new FirefoxDriver();
		
		
		//webdriver upcasting from chromedriver &launching
		WebDriver driver=new ChromeDriver();
		
		//navigate to url
      driver.get("https://www.facebook.com/");
      
      //get the title of the url
      String title=driver.getTitle();
      System.out.println(title);

                 
      //close the browser
//       driver.close();
		
//		driver.quit();
		
		//another method to navigate
		driver.navigate().to("https://www.instagram.com/");
      Thread.sleep(2000);
       driver.navigate().back();
       Thread.sleep(2000);
       driver.navigate().forward();
       Thread.sleep(3000);
       driver.navigate().refresh();
       Thread.sleep(2000);
       
       //to maximize the window
       driver.manage().window().maximize();
       //to minimize the window 
       driver.manage().window().minimize();
       driver.quit();
     
	}
}
