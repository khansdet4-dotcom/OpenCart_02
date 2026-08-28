package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Account;
import pageObject.HomePage;
import pageObject.Login;
import testBase.BaseClass;
import utilities.DataProviders;


public class TC_002_Login_DDT extends BaseClass{

	@Test(dataProvider = "LoginData",dataProviderClass=DataProviders.class,groups= "Regression")
	public void verify_login_DDT(String email,String pass, String exp) {
		
	logger.info("start tc2 ******");	
	
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();

	logger.info("login ******");	
	Login lg = new Login(driver);
	lg.enterEmail(email);
	logger.info("email enter ******");
	lg.enterPassword(pass);
	logger.info("enter pass ******");
	lg.clickLoginBtn();
	logger.info("clcik login btn ******");	
	
	System.out.println("EMAIL = " + email);
	System.out.println("PASSWORD = " + pass);
	System.out.println("EXPECTED = " + exp);
	Account aa = new Account(driver);
	boolean targetPage  =aa.validateMyAccountCreated();

	//logger.info("capture target page ******");
	if(exp.equalsIgnoreCase("valid")) {
		if(targetPage==true) {
			aa.logoutLnk();
			Assert.assertTrue(true);
			
		}
		else {
			Assert.assertTrue(false);
		}
	}
	else if(exp.equalsIgnoreCase("Invalid")) {
		if(targetPage==true) {
			aa.logoutLnk();
			Assert.assertTrue(false);
			
		}
		else {
			Assert.assertTrue(true);
		}
	}
	logger.info("validate  ******");
	
}
}
