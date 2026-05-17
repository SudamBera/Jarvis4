package com.jarvis.stepdefinitions;

import com.jarvis4.keyword.Keyword4;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SendOtpSteps {
	@Given("browser is opened and url is launched completely")
	public void openBrowserAndLaunchUrl() {
		Keyword4 keyword = new Keyword4();
		keyword.openbrowser("firefox");
		keyword.openUrl("https://www.myntra.com");
	}

	@When("user enters invalid phone number")
	public void user_enters_invalid_phone_number() {
	    
	}

	@Then("user should get error message")
	public void user_should_get_error_message() {
	    
	}
}
