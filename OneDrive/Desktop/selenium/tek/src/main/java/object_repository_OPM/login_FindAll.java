package object_repository_OPM;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class login_FindAll {
@Test
	public class login_Page {

		public void LoginPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		
		@FindAll({ @FindBy(xpath="//input[@id='usrename']"),@FindBy(name="username") })
		private WebElement usertxt;
		public WebElement getUsertxt() {
			return usertxt;
		}
		
		
		public WebElement getPwdtxt() {
			return pwdtxt;
		}

		@FindBy(id="password")
		private WebElement pwdtxt;
		

}
}