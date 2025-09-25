package com.opencartv121.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.opencartv121.pageobjects.AccountPage;
import com.opencartv121.pageobjects.HomePage;
import com.opencartv121.pageobjects.LoginPage;
import com.opencartv121.testbase.BaseClass;
import com.opencartv121.utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{

	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)
	public void verify_loginDDT(String email,String pwd,String exp) {
		log.info("Starting TC003_LoginDDT!!");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLoginLink();
		log.info("Login Link Clicked");

		LoginPage lp = new LoginPage(driver);
		lp.setEmail(properties.getProperty("userName"));
		lp.setPassword(properties.getProperty("password"));
		log.info("Email and Password values are Entered");
		
		lp.clickLoginBtn();
		log.info("Login Button Clicked");

		log.info("Validating the Login");
		AccountPage ap = new AccountPage(driver);
		boolean targetPage = ap.checkMyAccountLabel();

		if(exp.equalsIgnoreCase("Valid")) {
			if(targetPage==true) {
				ap.clickLogout();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid")) {
			if(targetPage==true) {
				ap.clickLogout();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		}
		catch(Exception e) {
			log.error("TC003_LoginDDT Failed!!!");
			Assert.fail();
		}
		log.info("TC003_LoginDDT Ended!!!");
	}
}
