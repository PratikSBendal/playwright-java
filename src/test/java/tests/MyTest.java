package tests;

import org.testng.annotations.Test;

import base.BaseTestFixture;
import pages.LoginPage;
import utils.ConfigReader;

public class MyTest extends BaseTestFixture{
	

@Test
public void verifyTitle()
{
	LoginPage loginpage = new LoginPage(page);
	test.info("Login test");
	page.navigate(ConfigReader.getBaseUrl());
	//handle cookie popup optional
	if(page.isVisible("button:has-text('Accept all')")) {
		page.click(("button:has-text('Accept all')"));
	}
	System.out.println("The Page Title is : " + page.title());
	loginpage.login(ConfigReader.getUsername(), ConfigReader.getPassword());
	
}
}
