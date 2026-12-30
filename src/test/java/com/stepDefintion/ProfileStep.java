package com.stepDefintion;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.asserts.SoftAssert;

import com.DriverFactory.DriverManager;
import com.pages.ProfilePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProfileStep {

	ProfilePage page = new ProfilePage(DriverManager.getDriver());
	private int beforeCount;
	SoftAssert soft = new SoftAssert();
	private boolean claimTapped;

	@Given("the user tap profile button")
	public void the_user_tap_profile_button() {
		page.clickProfile();
	}

	@When("the user should be verify the Admin Profile section")
	public void the_user_should_be_verify_the_admin_profile_section() {
		Assert.assertTrue(page.VerifyProfile(), "The Admin Control Center page is not displayed");
	}

	@When("the user tap on business moderation menu")
	public void the_user_tap_on_business_moderation_menu() {
		page.clickModeration();
	}

	@When("the approvals page is displayed")
	public void the_approvals_page_is_displayed() {
		page.verifyApprovalPage();
	}

	@Given("the user capture the current pending count")
	public void the_user_capture_the_current_pending_count() {

		page.clickProfile();
		page.clickModeration();
		claimTapped = false;
		try {
			beforeCount = page.getApprovalCount();
			System.out.println("Before Approve Count:" + beforeCount);
			if (beforeCount == 0) {
				soft.fail("No Claims to Reject");
				return;
			}
			page.clickApproveBtn();
			;
			claimTapped = true;
		} catch (Exception e) {
			soft.fail("Approve Failed:" + e.getMessage());
		}

	}

	@When("the user approve the tap pending business")
	public void the_user_approve_the_tap_pending_business() {
//------
	}

	@Then("the pending count should decrease by one")
	public void the_pending_count_should_decrease_by_one() {
		if (!claimTapped)
			return;
		boolean reduce = page.waitForApproveCount(beforeCount - 1);
		System.out.println("After Arroval Claim Count: " + page.getApprovalCount());
		soft.assertTrue(reduce, "Approve Pending list Not Reduced Before: " + beforeCount);
	}

	@When("the admin capture the current pending count")
	public void the_admin_capture_the_current_pending_count() {
		claimTapped = false;
		try {
			beforeCount = page.getApprovalCount();
			System.out.println("Before Approve Count:" + beforeCount);
			if (beforeCount == 0) {
				soft.fail("No Approve Count to Reject");
				return;
			}
			page.clickRejectBtn();
			;
			claimTapped = true;
		} catch (Exception e) {
			soft.fail("Approve Failed:" + e.getMessage());
		}
	}

	@When("the admin reject the first pending business")
	public void the_admin_reject_the_first_pending_business() {
//---------
	}

	@Then("the pending count should be decrease by one")
	public void the_pending_count_should_be_decrease_by_one() {
		if (!claimTapped)
			return;
		boolean reduce = page.waitForApproveCount(beforeCount - 1);
		System.out.println("After Arroval Claim Count: " + page.getApprovalCount());
		soft.assertTrue(reduce, "Approve Pending list Not Reduced Before: " + beforeCount);
	}

	@Then("admin tap on claims review")
	public void admin_tap_on_claims_review() {
		// page.clickProfile();
		// page.clickModeration();
		page.clickClaim();
	}

	@Then("the admin approve the claim")
	public void the_admin_approve_the_claim() {
		claimTapped = false;
		try {
			beforeCount = page.getClaimCount();
			System.out.println("Before Approve Claim Count:" + beforeCount);
			if (beforeCount == 0) {
				soft.fail("No Claims to Reject");
				return;
			}
			page.clickApproveClaim();
			claimTapped = true;
		} catch (Exception e) {
			soft.fail("Approve Failed:" + e.getMessage());
		}

	}

	@Then("the approve claims count should be decrease")
	public void the_approve_claims_count_should_be_decrease() {
		if (!claimTapped)
			return;
		boolean reduce = page.waitForClaimCount(beforeCount - 1);
		System.out.println("After Arroval Claim Count: " + page.getClaimCount());
		soft.assertTrue(reduce, "Approve Count Not Reduced Before: " + beforeCount);

	}

	@Then("the admin reject the claim")
	public void the_admin_reject_the_claim() {
		claimTapped = false;
		try {
			beforeCount = page.getClaimCount();
			System.out.println("Before Approve Claim Count:" + beforeCount);
			if (beforeCount == 0) {
				soft.fail("No Claims to Reject");
				return;
			}
			page.ClickRejectClaim();
			;
			claimTapped = true;
		} catch (Exception e) {
			soft.fail("Approve Failed:" + e.getMessage());
		}

	}

	@Then("the reject claims count should be decrease")
	public void the_reject_claims_count_should_be_decrease() {
		if (!claimTapped)
			return;
		boolean reduce = page.waitForClaimCount(beforeCount - 1);
		System.out.println("After Arroval Claim Count: " + page.getClaimCount());
		soft.assertTrue(reduce, "Claim Count Not Reduced Before: " + beforeCount);
	}

	@Given("the admin tap manage user")
	public void the_admin_tap_manage_user() {
		page.clickProfile();
		page.clickModeration();
		page.clickUsers();
	}

	@Then("the users count,platform members count listed members should match")
	public void the_users_count_platform_members_count_listed_members_should_match() {
		int platform = page.getPlatformCount();
		int usercard = page.getUserCount();
		int listedCount = page.getListedCount();
		System.out.println(usercard + " / " + platform + " / " + listedCount);
		soft.assertEquals(usercard, platform,"Listed Members MisMatch");
		soft.assertEquals(listedCount, platform,"Listed Member MisMatch");
		
		page.scrollUsers();
	}

	@Then("the admin tap suspend button")
	public void the_admin_tap_suspend_button() {
    page.clickSuspend();
	}

	@Then("the suspended button should be displayed")
	public void the_suspended_button_should_be_displayed() {
		
		Assert.assertTrue(page.verifySuspended(), "Suspended is not displayed");
		//soft.assertAll();
	}

	@Then("the admin tap restore button")
	public void the_admin_tap_restore_button() {
		page.clickRestore();
	}

	@Then("the suspend button should be displayed")
	public void the_suspend_button_should_be_displayed() {
		Assert.assertTrue(page.verifySuspend(), "Suspended is not displayed");
	}

}
