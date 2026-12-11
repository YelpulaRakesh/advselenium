package Generic_utility;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class Switchtowindows {
public void SwitchtowindowsByTitle( WebDriver driver,String partialTitle) {
	Set<String>allWindowHandle=driver.getWindowHandles();
		for( String Wh:allWindowHandle) {
	driver.switchTo().window(Wh);
	if(driver.getTitle().contains(partialTitle)) {
		break;
	}
}
}
}