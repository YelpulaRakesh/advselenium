package object_repository_OPM;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

 
public class OrganizationsPage {

	WebDriver driver;

	public OrganizationsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	

	@FindBy(name="search_text")
	private WebElement searchbar;
	
	@FindBy(name="search_field")
	private WebElement searchDD;
	
	@FindBy(name="submit")
	private WebElement searchBtn;
	
	@FindBy(xpath="//a[@title='Organizations']/../..//a[text()='del']")
	private WebElement deleteOrg;
	
	@FindBy(xpath="//img [@alt=\"Create Organization...\"]")
	private WebElement createNewOrgBtn;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getSearchbar() {
		return searchbar;
	}

	public WebElement getSearchDD() {
		return searchDD;
	}

	
	public WebElement getSearchBtn() {
		return searchBtn;
	}
	public WebElement getdeleteOrg() {
		return deleteOrg;
	}

	public WebElement getCreateNewOrgBtn() {
		return createNewOrgBtn;
	}
	
	/*
	 * @FindBy(xpath = "//img[@title='Create Organization...']") private WebElement
	 * createNewOrgBtn;
	 * 
	 * 
	 * public WebElement getCreateNewOrgBtn() { return createNewOrgBtn; }
	 * 
	 * 
	 * @FindBy(name="search_text") private WebElement searchBar;
	 * 
	 * 
	 * @FindBy(name="search_field") private WebElement searchDD;
	 * 
	 * @FindBy(name="submit") private WebElement searchNowBtn;
	 * 
	 * public WebElement getSearchNowBtn() { return searchNowBtn; }
	 * 
	 * 
	 * public WebElement getSearchBar() { return searchBar; }
	 * 
	 * 
	 * public WebElement getSearchDD() { return searchDD; }
	 * 
	 * public void searchIN() { WebElement dd=getSearchDD(); Select s=new
	 * Select(dd); s.selectByVisibleText(null);
	 * 
	 * }
	 */





	 

}
