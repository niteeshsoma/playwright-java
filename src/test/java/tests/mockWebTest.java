package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class mockWebTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeTest
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.setDefaultTimeout(5000);
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);
    }

    @Test(description = "sandbox for mock request")
    public void DemoTest() {
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        page.getByLabel("Email").fill("soma@eve.com");
        page.getByLabel("Password").fill("Password1!");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
//        page.pause();
        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        page.route("**/api/events**", route -> route.fulfill(
                new Route.FulfillOptions().setPath(Paths.get("src/main/resources/evetsMock.json"))
        ));
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
//        page.waitForTimeout(6000);
        Locator Mockcount = page.getByTestId("event-card");
        assertThat(Mockcount.first()).isVisible();
        Assert.assertEquals(Mockcount.count(), 5);

    }
        @Test
        public void routeResume(){
            System.out.println(page.title());
            assertThat(page).hasTitle("EventHub — Discover & Book Events");

            page.getByLabel("Email").fill("soma@eve.com");
            page.getByLabel("Password").fill("Password1!");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
//        page.pause();
            assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

            /////route resume for req mock
            page.getByTestId("nav-bookings").click();
            page.route("**api/bookings**",route -> route.resume(
                    new Route.ResumeOptions().setUrl("https://eventhub.rahulshettyacademy.com/bookings/84051")
            ));
//            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).first().click();
            assertThat(page.getByText("Couldn't load")).isVisible();

    }



}