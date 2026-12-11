package Generic_utility;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class switchingtowindows {
	public void SwitchtowindowsByTitle( WebDriver driver,String partialurl) {
		Set<String>allWindowHandle=driver.getWindowHandles();
			for( String Wh:allWindowHandle) {
		driver.switchTo().window(Wh);
		if(driver.getCurrentUrl().contains(partialurl)) {
			break;
		}
	}
	}

}
