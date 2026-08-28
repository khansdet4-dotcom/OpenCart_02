package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Account extends BasePage{

	public Account(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath ="//div[@class='list-group']/child::a[text()='Logout']")
	WebElement validateMyAccount;
	
	@FindBy(xpath ="(//a[text()='Logout'])[2]")
	WebElement logout;
	
	public boolean validateMyAccountCreated() {
		try {
		return validateMyAccount.isDisplayed();
		}
		catch(Exception e) {
			return false;
		}
	}
	
	public void logoutLnk() {
		logout.click();
	}
	
	
}
