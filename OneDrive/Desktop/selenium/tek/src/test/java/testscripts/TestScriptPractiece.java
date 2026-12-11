package testscripts;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import object_repository_OPM.login_Page;

public class TestScriptPractiece {

	@Test
	public void test() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		login_Page lp=new login_Page();
		lp.getNameTF().sendKeys("dfghj");
		lp.getEmailTF().sendKeys("dfgh");
		
	}
}
