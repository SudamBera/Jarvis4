package jarvis4;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.jarvis4.base.Locator4;
import com.jarvis4.base.TestBase4;
import com.jarvis4.keyword.Keyword4;
import com.jarvis4.pages.HomePage;
import com.jarvis4.pages.searchResultPage;
import com.jarvis4.waits.WaitFor4;
public class TestCases4 extends TestBase4 {

	private static final CharSequence KeysENTER = null;

	@Test

	public void m1() {
		RemoteWebDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com/");
		driver.findElement(By.cssSelector("div.desktop-query>input[placeholder*=\"Search for\"]")).sendKeys("levis",
				Keys.ENTER);
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.pollingEvery(Duration.ofMillis(500));
		wait.withTimeout(Duration.ofSeconds(60));
		wait.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("h3.product-brand"), 1));
		List<WebElement> productTitles = driver.findElements(By.cssSelector("h3.product-brand"));
		SoftAssert softly = new SoftAssert();
		for (WebElement productTitle : productTitles) {
			String text = productTitle.getText();
			System.out.println("checking+ :" + text);
			softly.assertTrue(text.contains("Levis"));
		}
		softly.assertAll();
		// driver.quit();
	}

	@Test
	public void m2() {
		Keyword4 keyword = new Keyword4();
		keyword.enterText("CSS", Locator4.searchComponent, "Levis", Keys.ENTER);
		WaitFor4.numberOfElementsToBeMoreThan("css", Locator4.PRODUCTTITLE, 1);
		List<String> productTitles = keyword.getTexts("css", Locator4.PRODUCTTITLE);
		SoftAssert softly = new SoftAssert();
		for (String productTitle : productTitles) {
			System.out.println("checking: " + productTitle);
			softly.assertTrue(productTitle.contains("Levis"));
		}

	}

	@Test
	public void usingPageObjectModel() throws InterruptedException {
		HomePage onHomepage = new HomePage();
		onHomepage.enterProductToSearch("Levis", Keys.ENTER);
		searchResultPage resultPage = new searchResultPage();
		resultPage.verifyProductTitleContains("levis");

	}

	@Test
	public void verifyToLoginSuccessfullWithValidCreadential() throws InterruptedException {
		RemoteWebDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com/login");

		WebElement element = driver.findElement(By.xpath("//input[@class=\"form-control mobileNumberInput\"]"));
		element.sendKeys("7540945774");
		driver.manage().window().maximize();
		Thread.sleep(60000);
		
		driver.findElement(By.xpath("//button[@id=\"allow\"]")).click();
		System.out.println("hi");
		// element.sendKeys(Keys.ENTER);

		driver.findElement(By.xpath("//div[@class=\"submitBottomOption\"]")).click();
 		// String MobileNumber=
		// driver.findElement(By.xpath("//input[@class=\"form-control
		// mobileNumberInput\"]")).sendKeys("7540945774");

	}
}
