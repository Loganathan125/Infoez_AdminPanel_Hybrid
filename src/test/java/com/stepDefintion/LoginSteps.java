package com.stepDefintion;

import org.testng.Assert;

import com.DriverFactory.DriverManager;
import com.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	LoginPage page = new LoginPage(DriverManager.getDriver());

	@Given("the user tap on sign-in button")
	public void the_user_tap_on_sign_in_button() {
		page.clicksignIn();
	}

	@Given("User is on login page")
	public void user_is_on_login_page() {
		Assert.assertTrue(page.isLoginPageDisplayed(), "Login page is not displayed ");
	}

	@Given("User enters the {string} of user")
	public void user_enters_the_of_user(String string) {
		page.enterUsername(string);
	}

	@Given("User enters the {string} of password")
	public void user_enters_the_of_password(String string) {
		page.enterPassword(string);
	}

	@When("User clicks the sign-in button")
	public void user_clicks_the_sign_in_button() {
		page.clickLogin();
	}

	@Then("User will navigate to the dashboard with {string}")
	public void user_will_navigate_to_the_dashboard_with(String result) {

		switch (result) {
		case "InValid1":
			String actual1 = page.gettextEmail();
			String actual2 = page.gettextPassword();

			Assert.assertEquals("\"email\" is not allowed to be empty".trim(), actual1);
			Assert.assertEquals("\"password\" is not allowed to be empty".trim(), actual2);
			System.out.println(page.gettextEmail());
			System.out.println(page.gettextPassword());
			break;
		case "InValid2":
			String actual3 = page.gettextEmail();
			String actual4 = page.gettextPassword();

			Assert.assertEquals("\"email\" must be a valid email".trim(), actual3);
			Assert.assertEquals("\"password\" length must be at least 6 characters long".trim(), actual4);
			break;
		case "InValid3":
			String actual5 = page.gettextPassword();
			Assert.assertEquals("\"password\" length must be at least 6 characters long".trim(), actual5);
			break;
		case "InValid4":
			String actual6 = page.LoginFailed();
			Assert.assertEquals("Login failed. Check your credentials and API connection.", actual6);
			break;
		case "InValid5":
			String actual7 = page.LoginFailed();
			Assert.assertEquals("Login failed. Check your credentials and API connection.", actual7);
			break;

		case "Invalid6":
			String actual8 = page.gettextEmail();
			Assert.assertEquals("\"email\" must be a valid email", actual8);
			break;
		case "InValid7":
			String actual9 = page.LoginFailed();
			Assert.assertEquals("Login failed. Check your credentials and API connection.", actual9);
			break;
		case "InValid8":
			String actual10 = page.gettextEmail();
			Assert.assertEquals("\"email\" must be a valid email", actual10);
			break;
		case "Invalid9":
			String actual11 = page.gettextEmail();
			Assert.assertEquals("\"email\" is not allowed to be empty", actual11);
			break;

		case "Invalid10":
			String actual12 = page.gettextPassword();
			Assert.assertEquals("\"password\" is not allowed to be empty", actual12);
			break;
		case "valid":
			String valid = page.gettextInfoez();
			Assert.assertEquals("Infoez", page.gettextInfoez());
			break;
		}

	}

}
