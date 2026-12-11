package Telpyramid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class working_with_Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
//		navigating with locators
		
//		name locator
		WebElement searchfield=driver.findElement(By.name("q"));
		searchfield.sendKeys("moblie");
		
		//id locator
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		
		//linktext locators
	    driver.findElement(By.linkText("Register")).click();
		Thread.sleep(4000);

		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(4000);
		
		//partiallink text locators
		driver.findElement(By.partialLinkText("Shopping")).click();
		
		//tagname locators
		driver.findElement(By.tagName("Computers")).click();	
		Thread.sleep(4000);
		
		//classname locators
		driver.findElement(By.className("search-box-text ui-autocomplete-input valid")).sendKeys("mobiles");
		Thread.sleep(4000);
		//cssSelectors locators
		
		driver.findElement(By.cssSelector("input[id='newsletter-email']"));
		
	}

}
