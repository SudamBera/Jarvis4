package com.jarvis4.keyword;

import java.awt.AWTException;
import java.awt.Robot;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import com.jarvis4.error.invalidBrowserError4;
import com.jarvis4.exceptions.InvalidSelectorException4;

public class Keyword4 {

	private static RemoteWebDriver driver = null;

	/**
	 * This method returns the driver instance. make sure, before calling this
	 * method one should call {@ code openBrwser(String browserName)} method so that
	 * it can be initialize driver instance
	 * 
	 * @return driver instance
	 * 
	 */
	public static RemoteWebDriver getDriver() {
		return driver;
	}

	public void openbrowser(String browserName) {
		if (browserName.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
			System.out.println("openening chrome browser");
		} else if (browserName.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
			System.out.println("openening Firefix Driver ");
		} else if (browserName.equalsIgnoreCase("Safari")) {
			driver = new SafariDriver();
			System.out.println("openening Safari browser ");
		} else {
			throw new invalidBrowserError4(browserName);
		}
	}

	public void openUrl(String url) {
		driver.get(url);
		System.out.println("launching url");
	}

	public void closeWindow() {
		driver.close();
		System.out.println("closing window");
	}

	public void quiteAllWindows() {
		driver.quit();
		System.out.println("Closing all windows");
	}

	public void clickon(WebElement element) {

		element.click();

	}

	public WebElement getWebElement(String locatorType, String locatorvalue) {
		if (locatorType.equalsIgnoreCase("id")) {
			return driver.findElement(By.id(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("CSS")) {
			return driver.findElement(By.cssSelector(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("xpath")) {
			return driver.findElement(By.xpath(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("className")) {
			return driver.findElement(By.className(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("tagname")) {
			return driver.findElement(By.tagName(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("name")) {
			return driver.findElement(By.name(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("lintText")) {
			return driver.findElement(By.linkText(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			return driver.findElement(By.partialLinkText(locatorvalue));
		} else {
			throw new InvalidSelectorException4(locatorType);
		}

	}

	public void clickon(String locatorType, String locatorvalue) {
		getWebElement(locatorType, locatorvalue).click();
	}

	public void enterText(String locatorType, String locatorvalue, CharSequence... text) {

		getWebElement(locatorType, locatorvalue).sendKeys(text);
	}

	public List<WebElement> getWebElements(String locatorType, String locatorvalue) {

		if (locatorType.equalsIgnoreCase("id")) {
			return driver.findElements(By.id(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("CSS")) {
			return driver.findElements(By.cssSelector(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("xpath")) {
			return driver.findElements(By.xpath(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("className")) {
			return driver.findElements(By.className(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("tagname")) {
			return driver.findElements(By.tagName(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("name")) {
			return driver.findElements(By.name(locatorvalue));

		} else if (locatorType.equalsIgnoreCase("lintText")) {
			return driver.findElements(By.linkText(locatorvalue));
		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			return driver.findElements(By.partialLinkText(locatorvalue));
		} else {
			throw new InvalidSelectorException4(locatorType);
		}
	}

	/**
	 * 
	 * @author Sudam.Bera
	 */

	public void hitKey(int keycode) {
		try {
			Robot robo = new Robot();
			robo.keyPress(keycode);
			robo.keyRelease(keycode);
		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	public List<String> getTexts(String locatorType, String locatorvalue) {
		List<String> texts = new ArrayList<String>();
		List<WebElement> elements = new ArrayList<WebElement>();
		elements = getWebElements(locatorType, locatorvalue);
		for (WebElement element : elements) {
			texts.add(element.getText());
		}
		return texts;
	}

	public void maximizeBrowser() {

		driver.manage().window().maximize();

	}

	public List<String> getTexts(List<WebElement> items) {
      List<String> texts = new ArrayList<String>();
      
       for (WebElement item : items) {
    	   texts.add(item.getText());
		
	}
        return texts;
		
	}
}
