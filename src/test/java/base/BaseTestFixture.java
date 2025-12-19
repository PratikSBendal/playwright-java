package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ConfigReader;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTestFixture {
	
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;
	
@BeforeMethod	
public void setUp(Method method)
{
	
	 extent = ExtentManager.getInstance();
	 test = extent.createTest(method.getName());
     PlaywrightFactory.initBrowser();
     page = PlaywrightFactory.getPage();
     page.setDefaultTimeout(ConfigReader.getTimeout());
}

@AfterMethod
public void tearDown(ITestResult result)
{
	if(result.getStatus() == ITestResult.FAILURE)
	{
		test.fail(result.getThrowable());
		String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
		
		System.out.println("*** screenshotPath : "+screenshotPath);
		String projectPath = System.getProperty("user.dir");
		
		String absoluteScreenshotPath = projectPath+"/"+screenshotPath;
		System.out.println(" *** absoluteScreenshotPath : "+absoluteScreenshotPath);
		
		test.addScreenCaptureFromPath(absoluteScreenshotPath, "screenshot");
	}else if(result.getStatus() == ITestResult.SUCCESS) {
		test.pass("Test Passed");
	} else {
		test.skip("Test Skipped");
	}
	
	extent.flush();
	PlaywrightFactory.closeBrowser();
}
}
