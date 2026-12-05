package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventsPage {

    Page page;
    String nav_events = "#nav-events";


    public EventsPage(Page page){
        this.page = page;
    }

    public void goToEvents(){
        page.locator(nav_events).click(new Locator.ClickOptions().setTimeout(12000));
//        page.navigate("https://eventhub.rahulshettyacademy.com/events");
//        page.waitForTimeout(9000);
//        page.locator(nav_events).click();
//        page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("/events")).click();

    }

    public Locator waitForEventsToLoad(){
        Locator eventcards = page.locator("#event-card");
        assertThat(eventcards.first()).isVisible();
        return eventcards;
    }

    public Locator findEventsCard(String titlecard){
        Locator eventcards = waitForEventsToLoad();
        System.out.println(eventcards.count());
        Locator targetCard = eventcards.filter(new Locator.FilterOptions().setHasText(titlecard));
        assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        return targetCard;

    }

    public String getSeatsCount(Locator targetCard){
//         findEventsCard(titleCard);
        System.out.println(targetCard.getByText("seats").innerText());
        String seatsText = targetCard.getByText("seats").innerText();

        return seatsText;
    }

    public bookingFormPage proceedToBooking(Locator targetCard){
//         = findEventsCard(titleCard);
        targetCard.locator("#book-now-btn").click();
        assertThat(page.getByText("Book Tickets")).isVisible();
        return new bookingFormPage(page);
    }

}
