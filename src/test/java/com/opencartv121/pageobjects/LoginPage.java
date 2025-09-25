package com.opencartv121.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	 public LoginPage(WebDriver driver) {
		super(driver);
	}
	 
	 @FindBy(xpath="//input[@id='input-email']")
	 WebElement email;
	 
	 @FindBy(xpath="//input[@id='input-password']")
	 WebElement password;
	 
	 @FindBy(xpath="//input[@value='Login']")
	 WebElement loginBtn;
	 
	 
	 public void setEmail(String mailId) {
		 email.sendKeys(mailId);
	 }
	 
	 public void setPassword(String pwd) {
		 password.sendKeys(pwd);
	 }
	 
	 public void clickLoginBtn() {
		 loginBtn.click();
	 }

}
