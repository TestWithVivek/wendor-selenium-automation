package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class BookingDraftPage extends StagingPage {
    private static final By HEADING = By.xpath("//*[self::h1 or self::h2][normalize-space()='Add New Booking']");
    private static final By FIRST_PARTNER = By.name("partner1Name");

    BookingDraftPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration);
        visible(HEADING);
    }

    public void enterFirstPartner(String name) {
        verifyOrigin();
        dismissGuide();
        enter(FIRST_PARTNER, name);
    }

    public String firstPartner() {
        return visible(FIRST_PARTNER).getDomProperty("value");
    }
}
