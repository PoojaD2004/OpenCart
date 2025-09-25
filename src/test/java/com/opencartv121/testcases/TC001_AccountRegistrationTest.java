package com.opencartv121.testcases;

import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.opencartv121.pageobjects.AccountRegistrationPage;
import com.opencartv121.pageobjects.HomePage;
import com.opencartv121.testbase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test(groups= {"sanity","master"})
	public void accountRegistration() {
		try {
			log.info("TestCase Started");
			HomePage hp= new HomePage(driver);
			hp.clickMyAccount();
			log.info("click on register");
			hp.clickRegister();

			AccountRegistrationPage ac = new AccountRegistrationPage(driver);
			log.info("Information Entered");
			ac.setFirstName(randomString());
			ac.setLastName(randomString());
			ac.setEmail(randomString() + "@gmail.com");
			ac.setTelephone(randomNumber());

			String password = randomAlpha();
			ac.setPassword(password);
			ac.setConfirmPassword(password);

			ac.clickAgree();
			ac.clickContinue();

			log.info("Validating message");
			String msg = ac.getConfirmMsg();
			
			
			Assert.assertEquals(msg, "Your Account Has Been Created!");
			log.info("Test Ended.....");
			
		} catch (Exception e) {


			log.error("Test failed due to exception: ", e);
		    log.info("Flushing logs before assertion failure...");
		    LogManager.shutdown();  // Force logs to be written
		    Assert.fail("Test case failed");
		}

	}

}
