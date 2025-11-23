package Test;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;
import Page.LoginPage;

public class LoginPageTest extends BaseTest {
	
	LoginPage login;
	
	@BeforeMethod
	public void initialization()
	{
		setup();
		login = new LoginPage(page);
	}
	
	@Test
	public void verifyLoginUserTest()
	{
		String actUrl = login.verifyLoginUser();
		String expUrl ="https://www.saucedemo.com/inventory.html";
		Assert.assertEquals(actUrl, expUrl);
	}
	
	
	
	@AfterMethod
	public void closeBrowser()
	{
		tearDown();
	}
}
