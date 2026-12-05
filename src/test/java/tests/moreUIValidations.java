package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class moreUIValidations {

    Playwright playwright;
    Browser browser;
    Page page;
    Page pageB;
    BrowserContext context;
    BrowserContext contextB;

    @BeforeMethod
    public void setUp(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        //browser incogmito or normal
        context = browser.newContext();
//        contextB = browser.newContext();
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
        page = context.newPage();
//        pageB = context.newPage();

        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");

    }

    @Test
    public void childWindowNav(){

        Locator blinkingText = page.locator(".blinkingText");
        Page newPage = context.waitForPage(() ->blinkingText.first().click());
        newPage.waitForLoadState();
        String childText = newPage.locator(".red").textContent();
        String halfText =  childText.split("at ")[1];
        String email = halfText.split(" ")[0];
        System.out.println(email);
        page.locator("#username").fill(email);
        System.out.println(page.getByLabel("Username:").inputValue());
        page.waitForTimeout(3000);

    }

    @Test
    public void UIControls(){
        Locator userBtn = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("User"));
        userBtn.click();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay")).click();
        Assert.assertTrue(userBtn.isChecked());
        Locator checkBoxTerms = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I Agree to the terms and conditions"));
        checkBoxTerms.check();
        checkBoxTerms.isChecked();

        page.getByRole(AriaRole.COMBOBOX).selectOption("Teacher");
        page.waitForTimeout(3000);


    }

    @AfterMethod
    public void teardown(){
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));
    }

}
