package base;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BasePageComp {

	protected Page page;

	public BasePageComp(Page page) {
		this.page = page;
	}

	protected Locator locator(String selector) {
		return page.locator(selector);
	}

	protected void click(String selector) {
		locator(selector).click();
	}

	protected void fill(String selector, String value) {
		locator(selector).fill(value);
	}

	protected String getTitle() {
		return page.title();
	}

}
