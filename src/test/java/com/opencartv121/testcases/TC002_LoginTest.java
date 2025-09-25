package com.opencartv121.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.opencartv121.pageobjects.AccountPage;
import com.opencartv121.pageobjects.HomePage;
import com.opencartv121.pageobjects.LoginPage;
import com.opencartv121.testbase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test(groups= {"regression","master"})
	public void login() {

		log.info("TC002 Started!!!");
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
			
			log.info("Test passed...");
			Assert.assertTrue(targetPage);
		} catch (Exception e) {
			log.error("Test failed..");
			Assert.fail();
		}
		
		log.info("TC002 Ended!!!");

	}
}
