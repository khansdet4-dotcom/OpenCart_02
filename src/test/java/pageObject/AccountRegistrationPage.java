package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(id="input-firstname")
	WebElement firstName;
	
	@FindBy(id ="input-lastname")
	WebElement lastName;
	
	@FindBy(id="input-email")
	WebElement email;
	
	@FindBy(id="input-telephone")
	WebElement telephone;
	
	@FindBy(id="input-password")
	WebElement password;
	
	@FindBy (id ="input-confirm")
	WebElement confirmPassword;
	
	@FindBy(xpath="(//input[@type=\"radio\"])[2]")
	WebElement radioBtn;
	
	@FindBy(xpath="//input[@name=\"agree\"]")
	WebElement checkBox;
	
	@FindBy(xpath="//input[@class=\"btn btn-primary\"]")
	WebElement continueBtn;
	
	
	public void setFirstName(String fname) {
		firstName.sendKeys(fname);
	}
	
	public void setlastName(String lname) {
		lastName.sendKeys(lname);
	}
	public void setemail(String mail) {
		email.sendKeys(mail);
	}
	public void setTelephone(String tel) {
		telephone.sendKeys(tel);
	}
	public void setPassword(String pass) {
		password.sendKeys(pass);
	}
	public void setconfirmPassword(String conPass) {
		confirmPassword.sendKeys(conPass);		
	}
	public void setRadioBtn() {
		radioBtn.click();
	}
	public void setCheckBox() {
		checkBox.click();
	}
	public void setContinueBtn() {
		continueBtn.click();
	}
	
	
}
