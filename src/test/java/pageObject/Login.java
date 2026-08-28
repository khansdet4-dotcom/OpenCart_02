package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login extends BasePage{
	
	public Login(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath ="//input[@id='input-email']")
	WebElement email;
	
	@FindBy(id = "input-password")
	WebElement password;
	
	@FindBy(xpath = "//input[@type='submit']")
	WebElement loginBtn;
	
	public void enterEmail(String mail) {
		email.sendKeys(mail);
	}
	public void enterPassword(String pass) {
		password.sendKeys(pass);
	}
	public void clickLoginBtn() {
		loginBtn.click();
	}

}
