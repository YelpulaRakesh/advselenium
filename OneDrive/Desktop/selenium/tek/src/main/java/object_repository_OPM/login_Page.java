package object_repository_OPM;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login_Page {

	public void LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id = "name")
	private WebElement nameTF;
	
	
	@FindBy(id="email")
	private WebElement emailTF;
	
	
	public WebElement getNameTF() {
		return nameTF;
	}
	public WebElement getEmailTF() {
		return emailTF;
	}
}
