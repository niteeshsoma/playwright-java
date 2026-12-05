package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class dashboardPage {
    Page page;

    public dashboardPage(Page page){
        this.page = page;
    }

    public void waitForEevntstoWait(){
        assertThat(page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

    }
}
