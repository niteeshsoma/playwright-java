package tests;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildTest extends testBase{


    @Test(description = "framework design")
    public void DemoTest(){
        String eventTitle = "automation event1";

        loginPage loginPage = new loginPage(page,baseurl);
        loginPage.loginToApplication();
        dashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEevntstoWait();
        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createEvent(eventTitle,
                "this is automation event",
                "Concert","Bangalore",
                "Automation venue","2026-12-30T10:00",
                "100.00","100");
        EventsPage eventsPage1 = new EventsPage(page);
        eventsPage1.goToEvents();
        eventsPage1.waitForEventsToLoad();
        Locator targetCard = eventsPage1.findEventsCard(eventTitle);
        String seatsNumBeforeBooking = eventsPage1.getSeatsCount(targetCard);
        bookingFormPage bookingFormPage = eventsPage1.proceedToBooking(targetCard);
        bookingFormPage.fillAndConfirmBooking("automation test","automation@test.com","1234567890");




/////////Step2

        //asertion will wait for 5secs
        //Actions default wait time is 10sec


//        String bokingRef = page.locator("span[class*='booking-ref']").innerText();
//        System.out.println(bokingRef);
//        page.getByText("View My Bookings").click();
////        String actualBooking = page.locator("#booking-id").innerText();
////        Assert.assertEquals(actualBooking.trim(), bokingRef.trim());
//        Locator bookingsCards = page.locator("#booking-card");
//        Locator ActualBooking = bookingsCards.filter(new Locator.FilterOptions().setHasText(bokingRef));
//        assertThat(ActualBooking).isVisible();
//        String count = seatsNumBeforeBooking.split(" ")[0];
//        int number = Integer.parseInt(count);
//        System.out.println(number);
    }

    @AfterMethod
    public void tearDown(){

    }
}
