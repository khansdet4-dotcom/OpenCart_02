package testCase;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObject.AccountRegistrationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class AccountRegristrationTest extends BaseClass{


	@Test(groups = {"Sanity","Regression"})
	public void verify_account_regristration() {
		//logger.info("Home page*");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		//logger.info("Clicked on My Account *");
	    hp.clickRegister();
	    logger.info("Clicked on Register Link *");
	    
	    AccountRegistrationPage ar = new AccountRegistrationPage(driver);
	    //logger.info("Providing customer details*");
	    ar.setFirstName(randomString().toUpperCase());
	    ar.setlastName(randomString().toLowerCase());
	    ar.setemail(randomString()+"@gmail.com");
	    ar.setTelephone(randomNumber());
	    String x= randomAlphaNumeric();
	    ar.setPassword(x);
	    ar.setconfirmPassword(x);
	    ar.setRadioBtn();
	    ar.setCheckBox();
	    ar.setContinueBtn(); 
		}
		catch(Exception e) {
			//logger.error("	Test Failed **");
			//logger.debug("Debug logs..");
			Assert.fail(); 
		}
		logger.info("Finished***");
	}
	//My NAME IS ASHRAR KHAN
	//Code commit from login page branch
	
}
