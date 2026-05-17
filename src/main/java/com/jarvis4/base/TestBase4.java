package com.jarvis4.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.jarvis4.keyword.Keyword4;

public class TestBase4 {

	Keyword4 keyword = new Keyword4();

	@BeforeMethod
	public void setUp() throws Exception {

		keyword.openbrowser(config4.getBrowserName());
		keyword.maximizeBrowser();
		keyword.openUrl(config4.getAppUrl("dev"));

	}

	@AfterMethod
	public void tearDown() throws Exception {

		keyword.quiteAllWindows();

	}
}
