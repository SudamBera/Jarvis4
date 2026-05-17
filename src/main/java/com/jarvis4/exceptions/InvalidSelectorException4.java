package com.jarvis4.exceptions;

public class InvalidSelectorException4 extends RuntimeException {

	String locatorType;
	
	
	public InvalidSelectorException4(String locatorType) {
		
		
		 this.locatorType=locatorType;
	}
	
	
	@Override
	public String getMessage() {
		
		return "InvalidSelector :"+locatorType;
	}
}
