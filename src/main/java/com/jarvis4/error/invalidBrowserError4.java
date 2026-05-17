package com.jarvis4.error;

public class invalidBrowserError4 extends Error{

	String browserName;
	
	 public invalidBrowserError4( String browserName){
		
		 this.browserName=browserName;
	}
	
	 @Override
	public String getMessage() {
		
		return "invalid browserName :"+browserName;
	}
}
