package testCase;

import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Account;
import pageObject.HomePage;
import pageObject.Login;
import testBase.BaseClass;

public class TC_001_LoginTest extends BaseClass{

	
	
	@Test(groups = "Sanity")
	public void verify_login() {
		
	logger.info("start tc2 ******");	
	try {
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	Thread.sleep(3000);
	logger.info("login ******");	
	Login lg = new Login(driver);
	lg.enterEmail("ashrark40@gmail.com");
	logger.info("email enter ******");
	lg.enterPassword("Rocky@1234");
	logger.info("enter pass ******");
	lg.clickLoginBtn();
	logger.info("clcik login btn ******");	
	Account aa = new Account(driver);
	boolean targetPage  =aa.validateMyAccountCreated();
	Thread.sleep(3000);
	logger.info("capture target page ******");
	Assert.assertTrue(targetPage);
	logger.info("validate  ******");
	}
	catch(Exception e) {
	    e.printStackTrace();
	    Assert.fail();
	}
}
}
