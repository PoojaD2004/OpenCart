package com.opencartv121.pageobjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		
	}
	
	
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement firstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement telephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement password;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement confirmPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement agree;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btn;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement confirmMsg;
	
	
	
	public void setFirstName(String name) {
		 firstName.sendKeys(name);
	}
	public void setLastName(String name) {
		lastName.sendKeys(name);
	}
	
	public void setEmail(String emailId) {
		email.sendKeys(emailId);
	}
	
	public void setTelephone(String phone) {
		telephone.sendKeys(phone);
	}
		
	public void setPassword(String passwd) {
		password.sendKeys(passwd);
	}
	
	public void setConfirmPassword(String passwd) {
		confirmPassword.sendKeys(passwd);
	}
	
	 public void clickAgree() {
		 agree.click();
	 }

	 public void clickContinue() {
		 JavascriptExecutor js=(JavascriptExecutor) driver;
			js.executeScript("arguments[0].click()", btn);
	 }
	 
	 public String getConfirmMsg() {
		 try {
		 return confirmMsg.getText();
		 }catch(Exception e) {
			 return e.getMessage();
		 }
	 }
}
