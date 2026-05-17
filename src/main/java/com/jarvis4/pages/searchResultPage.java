package com.jarvis4.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import com.jarvis4.keyword.Keyword4;
import com.jarvis4.waits.WaitFor4;

public class searchResultPage {

	@FindBy(css = "h3.product-brand")
	public List<WebElement> productTitles;
	private By productTitle = By.cssSelector("h3.product-brand");

	public searchResultPage() {
		PageFactory.initElements(Keyword4.getDriver(), this);
	}

	public List<String> getProductTitles() {
		WaitFor4.numberOfElementsToBeMoreThan(productTitle, 1);
		Keyword4 keyword = new Keyword4();
		return keyword.getTexts(productTitles);

	}

	public void verifyProductTitleContains(String expectedText) {

		List<String> titles = getProductTitles();
		SoftAssert softly = new SoftAssert();
		for (String title : titles) {

			softly.assertTrue(title.contains(expectedText));
		}
		softly.assertAll();
	}
}
