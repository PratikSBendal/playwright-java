package base;

import com.microsoft.playwright.*;

import utils.ConfigReader;

public class PlaywrightFactory {

	private static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
	private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
	private static final ThreadLocal<Page> page = new ThreadLocal<>();

	public static void initBrowser() {
		playwright.set(Playwright.create());

		BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(ConfigReader.isHeadless())
				.setSlowMo(ConfigReader.getSlowMo());

		String browserName = ConfigReader.getBrowser().toLowerCase();

		switch (browserName) {
		case "firefox":
			browser.set(playwright.get().firefox().launch(options));
			break;

		case "webkit":
			browser.set(playwright.get().webkit().launch(options));
			break;

		case "chromium":
		default:
			browser.set(playwright.get().chromium().launch(options));
			break;
		}

		page.set(browser.get().newPage());
	}

	public static Page getPage() {
		return page.get();
	}

	public static void closeBrowser() {
		if (browser.get() != null)
			browser.get().close();
		if (playwright.get() != null)
			playwright.get().close();
	}
}
