package com.jarvis4.waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import com.jarvis4.exceptions.InvalidSelectorException4;
import com.jarvis4.keyword.Keyword4;

public class WaitFor4 {

	
	private static FluentWait wait=  null;
	
	 static {
		 
		wait = new FluentWait<WebDriver>(Keyword4.getDriver());
		wait.pollingEvery(Duration.ofMillis(300));
	    wait.withTimeout(Duration.ofSeconds(60));
	    wait.ignoring(NoSuchElementException.class);
	 }
	 
	 public static void numberOfElementsToBeMoreThan(String locatorType, String locatorvalue,int count) {
		 
		  By element =null;
		 if (locatorType.equalsIgnoreCase("id")) {
				element =By.id(locatorvalue);

			} else if (locatorType.equalsIgnoreCase("css")) {
				element =By.cssSelector(locatorvalue);

			} else if (locatorType.equalsIgnoreCase("xpath")) {
				element =By.xpath(locatorvalue);

			} else if (locatorType.equalsIgnoreCase("className")) {
				element =By.className(locatorvalue);

			} else if (locatorType.equalsIgnoreCase("tagname")) {
				element =By.tagName(locatorvalue);

			} else if (locatorType.equalsIgnoreCase("name")) {
				element =By.name(locatorvalue);

			} else if (locatorType.equalsIgnoreCase("lintText")) {
				element =By.linkText(locatorvalue);

			} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
				element =By.partialLinkText(locatorvalue);
			} else {
				throw new InvalidSelectorException4(locatorType);
			}
		 
		 wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(element, count));
		}

	public static void numberOfElementsToBeMoreThan(By productTitle, int count) {
		
		
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(productTitle, count));
	}
}
