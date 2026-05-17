package com.jarvis.stepdefinitions;

import java.util.Iterator;
import java.util.List;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Parameterization {

	private int i, j,x, r = 0;

	@Given("I have {int} and {int}")
	public void i_have_and(int i, int j) {
		this.i = i;
		this.j = j;

	}

	@When("I add them")
	public void i_add_them() {
		r = i + j;
	}

	@Then("verify if the result is prime")
	public void verify_if_the_result_is_prime() {

		int count = 1;

		 for (int i = 2; i < r; i++) {
			
			  if (r%i==0) {
				  count++;
				
			}
		}
		 if (count>2) {
			 System.out.println(r+ "is not a prime");
			
		}else {
			
			System.out.println(r+ "is a prime");
		}
	}

	@Given("I have  single number {int}")
	public void i_have_single_number(Integer int1) {
	   System.out.println(int1);
	   
	}
	@Given("I have a name {string}")
	public void acceptString(String s) {
		
		System.out.println("String is:"+ s);

	}	
	
	
	@Given("I have list of <RTO_Codes>")
	public void acceptRTOCodes(DataTable dt) {
		List rtoCodes =dt.asList();
		
		for(Object rtoCode:rtoCodes) {
			
			System.out.println(rtoCode);
		}

	}
@Given("I have {word}")	
public void acceptRTO_Details(String rtoCodes) {
	
System.out.println(rtoCodes);
}
}
