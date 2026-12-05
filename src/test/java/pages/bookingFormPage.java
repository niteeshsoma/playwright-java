package pages;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class bookingFormPage {

    Page page;
    private static final String customerName = "#customerName";
    private static final String emailField = "you@email.com";
    private static final String phoneField = "#phone";
    private static final String confirmBookingVer = "#confirm-booking";

    public bookingFormPage(Page page){
        this.page = page;
    }

    public void fillAndConfirmBooking(String firstName, String email, String phone){
//        page.locator("//button[text()=\"+\"]").click();
        page.locator(customerName).fill(firstName);
        page.getByPlaceholder(emailField).fill(email);
        page.locator(phoneField).fill(phone);
        page.locator(confirmBookingVer).click();

        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
    }

    public void logout(){
        page.locator("#logout-btn").click();
    }
}
