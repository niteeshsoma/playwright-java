package tests;

import com.microsoft.playwright.Locator;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtils;

import java.io.IOException;
import java.util.HashMap;

public class FrameworkBuildDataDrivenTest extends testBase{

    @DataProvider(name = "eventBookingData")
    public Object[][] eventBookingData() throws IOException {
        return DataProviderUtils.getJsonData("/src/main/resources/testData_TC1.json");

    }


    @Test(dataProvider = "eventBookingData", description = "framework design")
    public void DemoTest(HashMap<String,String> data){

        loginPage loginPage = new loginPage(page,baseurl);
        loginPage.loginToApplication();
        dashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEevntstoWait();
        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createEvent(
                data.get("titlePrefix"),
                data.get("description"),
                data.get("category"),
                data.get("city"),
                data.get("venue"),
                data.get("dateTime"),
                data.get("price"),
                data.get("totalseats"));
        EventsPage eventsPage1 = new EventsPage(page);
        eventsPage1.goToEvents();
        eventsPage1.waitForEventsToLoad();
        Locator targetCard = eventsPage1.findEventsCard(data.get("titlePrefix"));
        String seatsNumBeforeBooking = eventsPage1.getSeatsCount(targetCard);
        bookingFormPage bookingFormPage = eventsPage1.proceedToBooking(targetCard);
        bookingFormPage.fillAndConfirmBooking(data.get("firstName"),data.get("email"),data.get("phone"));
        bookingFormPage.logout();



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
