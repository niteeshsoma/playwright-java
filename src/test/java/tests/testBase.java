package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class testBase {
    Playwright playwright;
    Browser browser;
    Page page;
    String baseurl;


    @BeforeTest
    public void setUp() throws IOException {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/createdComp.properties");
        prop.load(fis);
        String browserName = prop.getProperty("browser");
        playwright = Playwright.create();

        if("firefox".equalsIgnoreCase(browserName)){
            browser = playwright.firefox().launch();
        } else if ("safari".equalsIgnoreCase(browserName)) {
//            browser =  playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser =  playwright.webkit().launch();
        } else {
//            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser = playwright.chromium().launch();
        }

        page = browser.newPage();
        page.setDefaultTimeout(8000);
        baseurl = prop.getProperty("qa.baseUrl");

    }
}
