package portfolio.qa.tests.portal;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.AccountPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class AccountWorkflowTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void vendorCanViewTheBusinessProfileTab() {
        AccountPage profile = signIn().openProfile();

        profile.selectTab("Business");

        assertEquals(profile.selectedTab(), "Business", "The business profile should become the active tab.");
    }

    @Test(groups = "authenticated")
    public void vendorCanBrowseSecurityAndMailSettings() {
        AccountPage settings = signIn().openSettings();
        assertTrue(settings.awaitSection("Email Settings"), "The mail settings should be displayed on arrival.");

        settings.selectTab("Security Settings");
        assertEquals(settings.selectedTab(), "Security Settings", "The security settings tab should become active.");

        settings.selectTab("Mail Settings");
        assertTrue(settings.awaitSection("Email Settings"), "Returning to Mail Settings should restore the panel.");
    }

    @Test(groups = "authenticated")
    public void vendorCanReviewBillingAndSubscriptionSettings() {
        AccountPage settings = signIn().openSettings();

        settings.selectTab("Billing Settings");
        assertEquals(settings.selectedTab(), "Billing Settings", "The billing section should open.");

        settings.selectTab("Subscription");
        assertEquals(settings.selectedTab(), "Subscription", "The subscription section should open.");
    }
}
