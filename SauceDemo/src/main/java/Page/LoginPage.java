package Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import Base.BaseTest;

public class LoginPage extends BaseTest{
	
	private Page page;
	private Locator username;
	private Locator password;
	private Locator loginBtn;
	
	public LoginPage(Page page)
	{
		this.page = page;
		username = page.locator("#user-name");
		password = page.locator("#password");
		loginBtn = page.locator("#login-button");
	}
	
	public String verifyLoginUser()
	{
		username.fill("standard_user");
		password.fill("secret_sauce");
		loginBtn.click();
		return page.url();
	}
	

}
