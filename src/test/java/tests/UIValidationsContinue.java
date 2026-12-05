package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UIValidationsContinue {

    Playwright playwright;
    BrowserContext context;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
//        context.tracing().start(new Tracing.StartOptions()
//                .setScreenshots(true)
//                .setSnapshots(true)
//                .setSources(true));
        page = context.newPage();
        page.setDefaultTimeout(8000);
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
    }
//    @AfterMethod
//    public void tearDown(){
//        context.tracing().stop(new Tracing.StopOptions()
//                .setPath(Paths.get("trace1.zip")));
//    }

    @Test
    public void moreValidations(){

        assertThat(page.getByPlaceholder("Hide/Show Example")).isVisible();
        page.locator("#hide-textbox").click();

        assertThat(page.getByPlaceholder("Hide/Show Example")).isHidden();
        page.onDialog(dialog->dialog.accept());
        page.locator("#alertbtn").click();
//        page.waitForTimeout(3000);
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Mouse Hover")).hover(new Locator.HoverOptions().setTimeout(3000));

//        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Top")).click(new Locator.ClickOptions().setTimeout(3000));
        FrameLocator framePage = page.frameLocator("#courses-iframe");
        framePage.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning Paths")).click();
        System.out.println(framePage.locator(".inner-box h1").innerText());
    }

    @Test
    public void screenshotsMethods(){
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pageScreenshot.png")));
        Locator displayEditBox = page.getByPlaceholder("Hide/Show Example");
        displayEditBox.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("editboxSs.png")));

    }

}
