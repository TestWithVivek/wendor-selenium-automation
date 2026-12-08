package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import portfolio.qa.config.ConfigurationReader;

public final class BookingsPage extends PortalSectionPage {
    private static final By STATUS_FILTER = By.cssSelector("button[role='combobox']");

    private final String bookingsUrl;

    BookingsPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration, "Bookings");
        bookingsUrl = driver.getCurrentUrl();
        configuration.verifyStagingOrigin(bookingsUrl);
    }

    public void selectStatus(String label) {
        verifyOrigin();
        dismissGuide();
        click(STATUS_FILTER);
        click(statusOption(label));
        wait.until(ExpectedConditions.attributeToBe(STATUS_FILTER, "data-state", "closed"));
    }

    public boolean isStatusSelected(String label) {
        click(STATUS_FILTER);
        boolean selected = "checked".equals(visible(statusOption(label)).getDomAttribute("data-state"));
        new Actions(driver).sendKeys(Keys.ESCAPE).perform();
        wait.until(ExpectedConditions.attributeToBe(STATUS_FILTER, "data-state", "closed"));
        return selected;
    }

    public BookingDraftPage startBookingDraft() {
        verifyOrigin();
        dismissGuide();
        click(button("Add New Booking"));
        return new BookingDraftPage(driver, configuration);
    }

    public BookingsPage returnFromUnsavedDraft() {
        verifyOrigin();
        driver.get(bookingsUrl);
        return new BookingsPage(driver, configuration);
    }

    private By statusOption(String label) {
        return By.xpath("//*[@role='option' and normalize-space()='" + label + "']");
    }
}
