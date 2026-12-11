package Telpyramid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class working_with_windowshandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   WebDriver driver=new ChromeDriver();
   driver.get("https://www.flipkart.com/");
   
   WebElement search = driver.findElement(By.name("q"));
   search.sendKeys("computers");
   driver.findElement(By.xpath("//*[local-name()='svg']")).click();
   
   driver.findElement(By.xpath("//img[@loading='eager']")).click();
   
   
   
	}

}