package id.co.pkp.retry;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/**
 * Created by IntelliJ IDEA.
 * Project : demo-playwright
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Date: 12/4/23
 * Time: 14:58
 * To change this template use File | Settings | File Templates.
 */
public class PopUpTest {
    private Playwright playwright;
    private Browser browser;
    private Page page;

    @BeforeTest
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://quotes.toscrape.com/search.aspx");
    }

    @AfterTest
    public void tearDown() {
        browser.close();
        playwright.close();
    }

    @Test(retryAnalyzer = Retry.class)
    public void popUp() throws Throwable {
        page.locator("#author").selectOption("Albert Einstein");
        page.locator("#tag").selectOption("change");
        page.locator("input[type='submit']").click();
        page.goBack();
        page.goForward();
    }

}
