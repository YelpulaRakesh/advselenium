package Telpyramid;

import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElements_method {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		
		//get all the links from the webpage
//		List<WebElement> links=driver.findElements(By.xpath("//a"));
		
		//iteration over collecting the list of links
//		for(int i=0;i<=links.size()-1;i++) {
//			String linktext=links.get(i).getText();
//			System.out.println(linktext);
			
			
		
		//getting the links urlslinks
//		for (WebElement elements:links) {
//			String url=elements.getAttribute("href");
//			System.out.println(url);
		List<WebElement> radiobtn=driver.findElements(By.xpath("//input[@type='radio'"));

		//getting the radio button elements
		for (WebElement element:radiobtn){
			Thread.sleep(2000);
			element.click();
			System.out.println("element.isSelected");
			
			driver.close();
		}
//		driver.close();

			
		}
		
	}


