package Base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseTest 
{
	public Playwright playwright;
	public Browser browser;
	public BrowserContext browserContext;
	public Page page;
	
	public void setup() 
	{
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
		browserContext = browser.newContext();
		page = browserContext.newPage();
		page.navigate("https://www.saucedemo.com/");
		
	}
	
	
	public void tearDown()
	{
		page.close();
		browserContext.close();
		browser.close();
		playwright.close();
	}
	

}
