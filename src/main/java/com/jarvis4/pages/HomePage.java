package com.jarvis4.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 import com.jarvis4.keyword.Keyword4;
public class HomePage {
	//WebElement

	@FindBy(css="div.desktop-query>input[placeholder*=\"Search for\"]")
public WebElement searchComponent;
	
	 public HomePage() {
		
		  PageFactory.initElements(Keyword4.getDriver(), this);
	}
	
	//Actions
 public void enterProductToSearch(CharSequence...productName ) {

    searchComponent.sendKeys(productName);

}
}
