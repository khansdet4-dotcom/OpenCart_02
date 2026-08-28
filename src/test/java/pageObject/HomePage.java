package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//a[span[normalize-space()='My Account']]")
	WebElement lnkMyAccount;
	    
    @FindBy(xpath="//a[normalize-space()='Register']")
    WebElement lnkRegrister;
    
    @FindBy(xpath= "//a[contains(text(),'Login')]")
	WebElement loginLnk;
	
	public void clickMyAccount() {
		lnkMyAccount.click();
	}
	public void clickRegister() {
		lnkRegrister.click();
	}
	
	public void clickLogin() {
		loginLnk.click();
	}
}
