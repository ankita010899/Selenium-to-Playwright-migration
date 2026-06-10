package org.example.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import java.util.Properties;
import org.example.playwright.util.TestDataProperties;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public abstract class BasePlaywrightTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    protected Properties testData;

    @BeforeClass(alwaysRun = true)
    public void startBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        testData = TestDataProperties.load();
    }

    @BeforeMethod(alwaysRun = true)
    public void openPage() {
        context = browser.newContext();
        page = context.newPage();
        page.setDefaultTimeout(15000);
        page.navigate(TestDataProperties.getProp(testData, "base.url"));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    @AfterMethod(alwaysRun = true)
    public void closePage() {
        if (page != null) {
            page.close();
            page = null;
        }
        if (context != null) {
            context.close();
            context = null;
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
