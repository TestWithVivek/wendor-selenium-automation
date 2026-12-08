package portfolio.qa.tests.portal;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.CalendarPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

public final class CalendarWorkflowTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void vendorCanSwitchBetweenCalendarViews() {
        CalendarPage calendar = signIn().openCalendar();

        calendar.selectView("Week");
        assertEquals(calendar.selectedView(), "Week", "The weekly calendar should become active.");

        calendar.selectView("Day");
        assertEquals(calendar.selectedView(), "Day", "The daily calendar should become active.");

        calendar.selectView("Month");
        assertEquals(calendar.selectedView(), "Month", "The monthly calendar should become active again.");
    }

    @Test(groups = "authenticated")
    public void vendorCanBrowseMonthsAndReturnToToday() {
        CalendarPage calendar = signIn().openCalendar();
        calendar.selectView("Month");
        String currentMonth = calendar.period();

        assertNotEquals(calendar.nextPeriod(), currentMonth, "Next should advance the calendar period.");
        assertEquals(calendar.previousPeriod(), currentMonth, "Previous should restore the original month.");
        calendar.previousPeriod();
        calendar.showToday();

        assertEquals(calendar.period(), currentMonth, "Today should return to the current month.");
    }

    @Test(groups = "authenticated")
    public void vendorCanCancelTheUnsavedUnavailabilityForm() {
        CalendarPage calendar = signIn().openCalendar();
        String currentPeriod = calendar.period();

        assertTrue(calendar.openUnavailabilityForm(), "Add Unavailability should open the draft form.");
        String syntheticDescription = "QA unsaved calendar note";
        calendar.enterUnavailabilityDescription(syntheticDescription);
        assertEquals(calendar.unavailabilityDescription(), syntheticDescription,
                "The unsaved form should retain its description.");

        assertTrue(calendar.cancelUnavailability(), "Cancel should close the draft form.");
        assertEquals(calendar.period(), currentPeriod, "Cancel should leave the calendar on the same period.");
    }
}
