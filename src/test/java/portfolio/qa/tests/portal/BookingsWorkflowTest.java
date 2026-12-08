package portfolio.qa.tests.portal;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.BookingDraftPage;
import portfolio.qa.pages.BookingsPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class BookingsWorkflowTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void vendorCanFilterConfirmedBookingsAndRestoreAllStatuses() {
        BookingsPage bookings = signIn().openBookings();

        bookings.selectStatus("Booking Confirmed");
        assertTrue(bookings.isStatusSelected("Booking Confirmed"),
                "Booking Confirmed should be checked in the filter menu.");

        bookings.selectStatus("All Status");
        assertTrue(bookings.isStatusSelected("All Status"), "Restoring All Status should remove the filter.");
        assertTrue(bookings.awaitTable(), "The unfiltered bookings table should be available again.");
    }

    @Test(groups = "authenticated")
    public void vendorCanFillAndLeaveAnUnsavedBooking() {
        BookingsPage bookings = signIn().openBookings();
        BookingDraftPage draft = bookings.startBookingDraft();
        String syntheticName = "QA Unsaved Partner";

        draft.enterFirstPartner(syntheticName);
        assertEquals(draft.firstPartner(), syntheticName, "The booking form should retain the typed name.");

        BookingsPage reopened = bookings.returnFromUnsavedDraft();
        assertEquals(reopened.heading(), "Bookings", "Reopening the list should leave the unsubmitted form.");
        assertTrue(reopened.awaitTable(), "The bookings table should be visible.");
    }
}
