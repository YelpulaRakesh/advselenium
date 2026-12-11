package Telpyramid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Relative_special_locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub


		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		//below relative locators
		driver.findElement(RelativeLocator.with(By.tagName(null)).below(By.id("")));
		//above relative locators
		driver.findElement(RelativeLocator.with(By.tagName(null)).above(By.id("")));
        //near relative locators
		driver.findElement(RelativeLocator.with(By.tagName(null)).near(By.id("")));
       //toRightof relative locators
		driver.findElement(RelativeLocator.with(By.tagName(null)).toRightOf(By.id("")));
		//toleftof relative locators
		driver.findElement(RelativeLocator.with(By.tagName(null)).toLeftOf(By.id("")));


	}

}
