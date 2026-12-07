package portfolio.qa.tests.portal;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.DashboardPage;
import portfolio.qa.pages.PortalSectionPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class PortalNavigationTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void vendorCanOpenTheBookingsList() {
        DashboardPage dashboard = signIn();

        PortalSectionPage bookings = dashboard.openBookings();

        assertEquals(bookings.heading(), "Bookings", "The sidebar should open the Bookings screen.");
        assertTrue(bookings.awaitTable(), "Bookings should show its list.");
    }

    @Test(groups = "authenticated")
    public void vendorCanOpenThePackagesList() {
        DashboardPage dashboard = signIn();

        PortalSectionPage packages = dashboard.openPackages();

        assertEquals(packages.heading(), "Packages", "The sidebar should open the Packages screen.");
        assertTrue(packages.awaitTable(), "Packages should show its list.");
    }

    @Test(groups = "authenticated")
    public void vendorCanOpenCalendarAndSeeTheViewOptions() {
        DashboardPage dashboard = signIn();

        PortalSectionPage calendar = dashboard.openCalendar();

        assertEquals(calendar.heading(), "Calendar", "The sidebar should open the calendar.");
        assertTrue(calendar.awaitButton("Today"), "The calendar should offer a shortcut to today.");
        assertTrue(calendar.awaitButton("Day"), "The day view should be available.");
        assertTrue(calendar.awaitButton("Week"), "The week view should be available.");
        assertTrue(calendar.awaitButton("Month"), "The month view should be available.");
    }

    @Test(groups = "authenticated")
    public void vendorCanOpenTheReviewsPage() {
        DashboardPage dashboard = signIn();

        PortalSectionPage reviews = dashboard.openReviews();

        assertEquals(reviews.heading(), "Reviews", "The reviews link should open the Reviews page.");
    }

    @Test(groups = "authenticated")
    public void vendorCanOpenTheMessagesPage() {
        DashboardPage dashboard = signIn();

        PortalSectionPage messages = dashboard.openMessages();

        assertEquals(messages.heading(), "Messages", "The messages link should open the Messages page.");
    }

    @Test(groups = "authenticated")
    public void vendorCanOpenTheTemplatesPage() {
        DashboardPage dashboard = signIn();

        PortalSectionPage templates = dashboard.openTemplates();

        assertEquals(templates.heading(), "Templates", "The templates link should open the Templates page.");
    }

    @Test(groups = "authenticated")
    public void vendorCanOpenTransactionHistory() {
        DashboardPage dashboard = signIn();

        PortalSectionPage transactions = dashboard.openTransactionHistory();

        assertEquals(transactions.heading(), "Transaction History", "The link should open transaction history.");
        assertTrue(transactions.awaitTable(), "The transaction history table should render.");
    }
}
