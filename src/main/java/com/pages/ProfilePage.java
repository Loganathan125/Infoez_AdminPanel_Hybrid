package com.pages;

import java.awt.Dimension;
import java.sql.DriverManager;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utilities.ElementUtilis;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ProfilePage {
	
	private ElementUtilis utils;
	private AppiumDriver driver;
	
	private By profile=AppiumBy.androidUIAutomator("new UiSelector().text(\"Profile\")");
	private By ProfilePage=AppiumBy.androidUIAutomator("new UiSelector().text(\"Admin control center\")");
	private By BusinessModeration=AppiumBy.androidUIAutomator("new UiSelector().text(\"Business moderation\")");
	private By Approval=AppiumBy.androidUIAutomator("new UiSelector().text(\" Approvals \")");
	private By approvalCount=AppiumBy.xpath("//android.widget.TextView[@text='Pending']/preceding::android.widget.TextView[translate(@text,'0123456789','')=''][3]");
    private By approveBtn=AppiumBy.xpath("(//android.widget.TextView[@text=\" Approve & verify \"])[1]");
	private By rejectBtn=AppiumBy.xpath("(//android.widget.TextView[@text=\" Reject \"])[1]");
    private By claims=AppiumBy.androidUIAutomator("new UiSelector().text(\" Claims \")");
	private By claimCount=AppiumBy.xpath("//*[@text='Claims']/preceding-sibling::*[15]");
	private By approveClaim=AppiumBy.xpath("(//*[contains(@content-desc,'Approve claim') or @text='Approve claim'])[1]");
	private By rejectClaim=AppiumBy.xpath("(//android.widget.TextView[@text=\" Reject \"])[1]");
	private By users=AppiumBy.androidUIAutomator("new UiSelector().text(\" Users \")");
	private By userCount=AppiumBy.xpath("//*[@text='Claims']/preceding-sibling::*[3]");
	private By platformMember=AppiumBy.xpath("//android.widget.TextView[starts-with(@text,'Platform members')]");
	private By MemberEmails=AppiumBy.xpath("//android.widget.TextView[contains(@text,'@')]");
	private By suspend=AppiumBy.xpath("(//android.widget.TextView[@text=\" Suspend \"])[1]");
	private By suspended=AppiumBy.xpath("//android.widget.TextView[@text=\"SUSPENDED\"]");
	private By restore=AppiumBy.xpath("//android.widget.TextView[@text=\" Restore \"]");
	
	public ProfilePage(AppiumDriver driver) {
		this.utils =new ElementUtilis(driver);
		this.driver=driver;
		
	}
	
	public void clickProfile() {
		utils.click(profile);
	}
	
	public boolean VerifyProfile() {
		return utils.isDisplayed(ProfilePage);
	}
	
	public void clickModeration() {
		utils.click(BusinessModeration);
	}
	
	public void verifyApprovalPage() {
		utils.isDisplayed(Approval);

	}
	public int getApprovalCount() {
		 utils.isDisplayed(approveBtn);
		 return Integer.parseInt(driver.findElement(approvalCount).getText().trim());
	}
	public void clickApproveBtn() {
		utils.click(approveBtn);
		}
	public void clickRejectBtn() {
		utils.click(rejectBtn);

	}
	public boolean waitForApproveCount(int expected) {
		try {
			return new WebDriverWait(driver, Duration.ofSeconds(15))
					.ignoring(StaleElementReferenceException.class)
					.until(d -> d.findElement(approvalCount).getText().trim().equals(String.valueOf(expected)));
		}catch(org.openqa.selenium.TimeoutException e) {
			return false;
		}
	}
	//===========================
	public int getClaimCount() {
		 utils.isDisplayed(approveClaim);
		 return Integer.parseInt(driver.findElement(claimCount).getText().trim());
	}
	
	public void clickApproveClaim() {
	utils.click(approveClaim);

	}
	
	public boolean waitForClaimCount(int expected) {
		try {
			return new WebDriverWait(driver, Duration.ofSeconds(15))
					.ignoring(StaleElementReferenceException.class)
					.until(d -> d.findElement(claimCount).getText().trim().equals(String.valueOf(expected)));
		}catch(org.openqa.selenium.TimeoutException e) {
			return false;
		}
	}
	
	public void clickClaim() {
		utils.click(claims);
	}
	
	 public void ClickRejectClaim() {
		utils.click(rejectClaim);

	}
	 //=============================
	 public void clickUsers() {
	utils.click(users);

	}
	 private int number(By locator) {
		 String text=driver.findElement(locator).getText();
		 return Integer.parseInt(text.replaceAll("\\D", ""));
		 
	 }
	 public int getUserCount() {
		return number(userCount);
	}
	 public int getPlatformCount() {
		 new WebDriverWait(driver, Duration.ofSeconds(20))
		 .until(d -> number(platformMember)>0);
		 return number(platformMember);
	 }
	 public int getListedCount() {
		Set<String> seen=new HashSet<>();
		 org.openqa.selenium.Dimension size = driver.manage().window().getSize();
		int noNew=0;
		
		while(noNew<3) {
			int before=seen.size();
			for(WebElement e: driver.findElements(MemberEmails)) {
				String text = e.getText().trim();
				if(text.matches("[^@\\s]+@[^\\s]+\\.[^@\\s]+"))
				seen.add(text);
			}
			noNew=(seen.size()==before) ? noNew+1:0;
			utils.swipeDown();
		}
		new TreeSet<>(seen).forEach(System.out::println);
		System.out.println("Total: "+seen.size());
		return seen.size();

	}
	 
	 public void scrollUsers() {
		utils.scrollToElementByText("Claims");

	}
	 
	 public void clickSuspend() {
		utils.click(suspend);

	}
	 public boolean verifySuspended() {
		return utils.isDisplayed(suspended);

	}
	 public void clickRestore() {
		utils.click(restore);

	}
	 public boolean verifySuspend() {
		return utils.isDisplayed(suspend);

	}
	 

}
