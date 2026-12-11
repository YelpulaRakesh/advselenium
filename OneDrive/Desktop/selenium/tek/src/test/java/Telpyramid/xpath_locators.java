package Telpyramid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_locators {

	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
//		navigating to link
		//relative xpath
//		driver.findElement(By.xpath("(//input[@type='text'])[1]")).click();
//				Thread.sleep(2000);
//				
		//@should be used except in text elements
//        driver.findElement(By.xpath("//a[text()='Register']")).click();
//		Thread.sleep(2000);
		
//		driver.findElement(By.xpath("//a[text()='Log in']")).click();
//		Thread.sleep(2000);
//		
		//contains menthod(//a[contains9=(AN,'AV')])
		driver.findElement(By.xpath("//a[contains(text(),'Books')]")).click();
		Thread.sleep(2000);
		
		//starts-with method in relative xpath:::
//		tagname[starts-with @AN,'AV')] ----syntax for starts -with method
//		tagname[starts with textname,'textvalue')] ----syntax  with text attribute in xpath method
		
		
		//svg locators
		//these are used to find the WE directly by the syntax ( //*[local-name()='svg'] )
		// if that has clild then the syntax is  //*[local-name()='svg']/*[name()='tagname'].......
		
		
		}

}
