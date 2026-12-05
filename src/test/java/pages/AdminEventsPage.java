package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdminEventsPage {

    Page page;

    private static final String eventTitle = "#event-title-input";
    private static final String describeEvent = "Describe the event…";
    private static final String category = "Category";
    private static final String location = "e.g. Bangalore";
    private static final String venue = "#venue";
    private static final String dateTime = "[id=\"event-date-&-time\"]";
    private static final String price = "0.00";
    private static final String totalSeats = "#total-seats";
    private static final String addEventButton = "#add-event-btn";
    private static final String eventCreatedMessage = "Event created!";

    public AdminEventsPage(Page page) {
        this.page = page;
    }

    public void goTo() {

        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }

    public void createEvent(String title, String description, String categoryOption, String locationValue, String venueValue, String dateTimeValue, String priceValue, String totalSeatsValue) {
        page.locator(eventTitle).fill(title, new Locator.FillOptions().setTimeout(10000));
        page.getByPlaceholder(describeEvent).fill(description);
        page.getByLabel(category).selectOption(categoryOption);
        page.getByPlaceholder(location).fill(locationValue);
        page.locator(venue).fill(venueValue);
        page.locator(dateTime).fill(dateTimeValue);
        page.getByPlaceholder(price).fill(priceValue);
        page.locator(totalSeats).fill(totalSeatsValue);
//        page.waitForTimeout(3000);
        page.locator(addEventButton).click();
        assertThat(page.getByText(eventCreatedMessage)).isVisible();
        page.waitForTimeout(3000);
    }

}
