package portfolio.qa.tests.auth;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.DashboardPage;
import portfolio.qa.pages.LoginPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class AuthenticatedSessionTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void validAccountOpensTheDashboard() {
        DashboardPage dashboard = signIn();

        assertEquals(dashboard.heading(), "Dashboard", "The vendor account should land on Dashboard.");
        assertTrue(dashboard.awaitCalendarSummary(), "The calendar summary should be visible.");
        assertTrue(dashboard.awaitPackageSummary(), "The packages summary should be visible.");
        assertTrue(dashboard.awaitSummaryTable(), "The dashboard should render its summary table.");
    }

    @Test(groups = "authenticated")
    public void signedInVendorCanReloadTheDashboard() {
        DashboardPage dashboard = signIn();

        DashboardPage reloaded = dashboard.reload();

        assertEquals(reloaded.heading(), "Dashboard", "Refreshing should preserve the authenticated session.");
        assertTrue(reloaded.awaitCalendarSummary(), "Authenticated content should render after refreshing.");
    }

    @Test(groups = "authenticated")
    public void confirmedLogoutProtectsTheBookingsPage() {
        DashboardPage dashboard = signIn();

        LoginPage signInPage = dashboard.logOut();

        assertEquals(signInPage.heading(), "Sign In", "Confirmed logout should return to sign-in.");
        assertTrue(signInPage.isFormVisible(), "Sign-in controls should be available again.");

        LoginPage protectedRoute = signInPage.requestProtectedBookingsPage();
        assertEquals(protectedRoute.heading(), "Sign In", "Reopening Bookings should require authentication.");
        assertTrue(protectedRoute.isFormVisible(), "The protected route should present the sign-in form.");
    }
}
