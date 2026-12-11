package Telpyramid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class working_with_actionclass_methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		//working with movetoElement method
		
//		Creating an object to an Action class
		Actions action=new Actions(driver);
		
//		move to Element
		WebElement Computers=driver.findElement(By.xpath("//a[contains(text(),'Computers')][1]"));
		action.moveToElement(Computers).build().perform();
		Thread.sleep(2000);
		
		WebElement Desktops=driver.findElement(By.xpath("//a[contains(text(),'Desktops')]"));
		action.moveToElement(Desktops).click().build().perform();
		
		
	}

}
