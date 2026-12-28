package com.pages;

import org.openqa.selenium.By;

import com.utilities.ElementUtilis;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LoginPage {
	private ElementUtilis utils;
	private By signin=AppiumBy.androidUIAutomator("new UiSelector().text(\"Sign in\")");
	private By LoginDisp=AppiumBy.androidUIAutomator("new UiSelector().text(\"Infoez\")");
	private By Username = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter email\")");
	private By Password = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter password\")");
	private By LoginBtn	=	AppiumBy.androidUIAutomator("new UiSelector().description(\"Login\")");
	private By DashDisp =AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(2)");
    private By valid=AppiumBy.androidUIAutomator("new UiSelector().text(\"Infoez\")");
    
    private By EmailMessage=AppiumBy.xpath("//android.widget.TextView[@text=\"Email\"]//following-sibling::android.widget.EditText[1]//following-sibling::android.view.View");
    private By PasswordMesssage=AppiumBy.xpath("//android.widget.TextView[@text=\"Password\"]//following-sibling::android.widget.EditText[1]//following-sibling::android.view.View");
  //  private By invalidPassword1=AppiumBy.androidUIAutomator("\"password\" length must be at least 6 characters long");
	private By loginFailed=AppiumBy.androidUIAutomator("new UiSelector().text(\"Login failed. Check your credentials and API connection.\")");
    
    
    
	public LoginPage(AppiumDriver driver) {
		this.utils =new ElementUtilis(driver);
		
	}
	
	
	public boolean isLoginPageDisplayed() {
		return utils.isDisplayed(LoginDisp);
	}
	
	public void enterUsername(String string) {
		utils.sendKeys(Username, string);
	}
	
	public void enterPassword(String string) {
		utils.sendKeys(Password, string);
	}
	
	public void clickLogin() {
		utils.click(LoginBtn);
	}
	
	public boolean IsDashboardDisplayed() {
		return utils.isDisplayed(DashDisp);
	}
	public void clicksignIn() {
		utils.click(signin);
	}
	public String gettextInfoez() {
		
         return utils.getText(valid);
	}
	public String gettextEmail() {
		return utils.getText(EmailMessage);
	}
	
	public String gettextPassword() {
		return utils.getText(PasswordMesssage);
	}
//	public String gettextPassword1() {
//		return utils.getText(invalidPassword1);
//		
//
//	}
	public String LoginFailed() {
		return utils.getText(loginFailed);
		
	}
	
}
