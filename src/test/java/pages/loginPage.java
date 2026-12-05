package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class loginPage {

    Page page;
    String baseurl;
    private static final String email_Placeholder = "you@email.com";
    private static final String password_Label = "Password";


    public loginPage(Page page, String baseurl){
        this.page = page;
        this.baseurl = baseurl;
    }

    public dashboardPage loginToApplication(){

        page.navigate(baseurl);
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        page.getByPlaceholder(email_Placeholder).fill("soma1@eve.com");
        page.getByLabel(password_Label).fill("Password1!");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign In")).click();

        dashboardPage dashboardPage = new dashboardPage(page);
//        dashboardPage.waitForEevntstoWait();
        return dashboardPage;
    }
}
