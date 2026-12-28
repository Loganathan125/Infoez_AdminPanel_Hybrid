package com.pages;

import org.openqa.selenium.By;

import com.utilities.ElementUtilis;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class CreateAccountPage {
	private ElementUtilis utils;
	
	 private By signIn=AppiumBy.androidUIAutomator("new UiSelector().text(\"Sign in\")");
	 private By createAccounBtn=AppiumBy.androidUIAutomator("new UiSelector().text(\"Create account\")");
	 private By CustomerIcon=AppiumBy.androidUIAutomator("new UiSelector().description(\", Customer, Discover trusted local places\")");
	 private By businessIcon=AppiumBy.androidUIAutomator("new UiSelector().description(\", Business owner, List and grow your business\")");
	 private By name1=AppiumBy.androidUIAutomator("new UiSelector().text(\"Your name\")");
	 private By email1=AppiumBy.androidUIAutomator("new UiSelector().text(\"Email address\")");
	 private By password1=AppiumBy.androidUIAutomator("new UiSelector().text(\"Create password\")");
	 private By register=AppiumBy.androidUIAutomator("new UiSelector().text(\"Register\")");
	 private By registerSuccess=AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"toastText2\")");
	 
	 private By invalidName=AppiumBy.xpath("//android.widget.TextView[@text=\"Name\"]//following-sibling::android.view.View");
	 private By invalidEmail=AppiumBy.xpath("//android.widget.TextView[@text=\"Email\"]//following-sibling::android.view.View");
	 private By invalidPassword=AppiumBy.xpath("//android.widget.TextView[@text=\"Password\"]//following-sibling::android.view.View");
	// private By valid=AppiumBy.xpath("//android.widget.TextView[@text=\"Infoez\"]//following-sibling::android.widget.TextView[1]");
	private By valid=AppiumBy.androidUIAutomator("new UiSelector().text(\"Login with your email and password.\")");
	
	public CreateAccountPage(AppiumDriver driver) {
		this.utils =new ElementUtilis(driver);
		
	}
	
	public void clickSignIn() {
		utils.click(signIn);

	}
	public void clickCreateAccountBtn() {
		utils.click(createAccounBtn);

	}
	
	
	public void clickCustomerIcon() {
		utils.click(CustomerIcon);
	}
	
	public void clickBusinessIcon() {
		utils.click(businessIcon);
	}
	
	public void userName(String string) {
		utils.sendKeys(name1, string);

	}
	public void enteremail(String string) {
		utils.sendKeys(email1, string);

	}
	public void enterPassword(String string) {
		utils.sendKeys(password1, string);

	}
	public void clickRegister() {
		utils.click(register);

	}
	public boolean registerSuccessDisplayed() {
		return utils.isDisplayed(registerSuccess);
		

	}
	public void scrollRegister() {
		utils.scrollToElementByText("Register");

	}
	public String invalidName() {
		return utils.getText(invalidName);
		
	}
	public String invalidEmail() {
		return utils.getText(invalidEmail);
		
	}
	public String invalidPassword() {
		return utils.getText(invalidPassword);
		

	}
	public boolean veriyfValid() {
		return utils.isDisplayed(valid);

	}
}
