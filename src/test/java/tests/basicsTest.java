package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class basicsTest {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeTest
    public void setUp(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.setDefaultTimeout(5000);
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);
    }

    @Test(description = "event hub login")
    public void DemoTest(){
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        page.getByLabel("Email").fill("soma@eve.com");
        page.getByLabel("Password").fill("Password1!");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign In")).click();
//        page.pause();
        assertThat(page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
        page.locator("#event-title-input").fill("automation event1", new Locator.FillOptions().setTimeout(10000));
        page.getByPlaceholder("Describe the event…").fill("qa automation test 1");
        page.getByLabel("Category").selectOption("Concert");
        page.getByPlaceholder("e.g. Bangalore").fill("Hyderabad");
        page.locator("#venue").fill("hitec city");
        page.locator("[id=\"event-date-&-time\"]").fill("2026-12-12T12:12");
        page.getByPlaceholder("0.00").fill("100");
        page.locator("#total-seats").fill("10");
//        page.waitForTimeout(3000);
page.locator("#add-event-btn").click();
assertThat(page.getByText("Event created!")).isVisible();

/////////Step2
        page.locator("#nav-events").click(new Locator.ClickOptions().setTimeout(12000));
        Locator eventcards = page.locator("#event-card");
        System.out.println(eventcards.count());
        Locator targetCard = eventcards.filter(new Locator.FilterOptions().setHasText("automation event1"));
        //asertion will wait for 5secs
        //Actions default wait time is 10sec
        assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));

        System.out.println(targetCard.getByText("seats").innerText());
        String seatsBefore = targetCard.getByText("seats").innerText();
        targetCard.locator("#book-now-btn").click();
        assertThat(page.getByText("Book Tickets")).isVisible();

        page.locator("//button[text()=\"+\"]").click();
        page.locator("#customerName").fill("soma");
        page.getByPlaceholder("you@email.com").fill("soma@eve.com");
        page.locator("#phone").fill("1231231231");
        page.locator("#confirm-booking").click();
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
        String bokingRef = page.locator("span[class*='booking-ref']").innerText();
        System.out.println(bokingRef);
        page.getByText("View My Bookings").click();
//        String actualBooking = page.locator("#booking-id").innerText();
//        Assert.assertEquals(actualBooking.trim(), bokingRef.trim());
        Locator bookingsCards = page.locator("#booking-card");
        Locator ActualBooking = bookingsCards.filter(new Locator.FilterOptions().setHasText(bokingRef));
        assertThat(ActualBooking).isVisible();
        String count = seatsBefore.split(" ")[0];
        int number = Integer.parseInt(count);
        System.out.println(number);
    }

    @AfterMethod
    public void tearDown(){

    }
}
