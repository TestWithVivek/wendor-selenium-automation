package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class DashboardPage extends StagingPage {
    private static final By HEADING = By.xpath("//h1[normalize-space()='Dashboard']");
    private static final By CALENDAR = By.xpath("//h2[normalize-space()='Calendar']");
    private static final By PACKAGES = By.xpath("//h2[normalize-space()='Packages']");
    private static final By SUMMARY_TABLE = By.tagName("table");
    private static final By ACCOUNT_MENU = By.cssSelector("div[aria-haspopup='menu']");
    private static final By LOGOUT = By.xpath("//*[@role='menuitem' and normalize-space()='Logout']");
    private static final By CONFIRM_LOGOUT = By.xpath("//*[@role='dialog']//button[normalize-space()='Yes']");

    DashboardPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration);
        visible(HEADING);
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public boolean awaitCalendarSummary() {
        return visible(CALENDAR).isDisplayed();
    }

    public boolean awaitPackageSummary() {
        return visible(PACKAGES).isDisplayed();
    }

    public boolean awaitSummaryTable() {
        return visible(SUMMARY_TABLE).isDisplayed();
    }

    public DashboardPage reload() {
        verifyOrigin();
        driver.navigate().refresh();
        return new DashboardPage(driver, configuration);
    }

    public LoginPage logOut() {
        verifyOrigin();
        click(ACCOUNT_MENU);
        click(LOGOUT);
        click(CONFIRM_LOGOUT);
        return new LoginPage(driver, configuration);
    }

    public PortalSectionPage openBookings() {
        return openSection("/booking", "Bookings");
    }

    public PortalSectionPage openPackages() {
        return openSection("/package", "Packages");
    }

    public PortalSectionPage openCalendar() {
        return openSection("/calendar", "Calendar");
    }

    public PortalSectionPage openReviews() {
        return openSection("/google-reviews", "Reviews");
    }

    public PortalSectionPage openMessages() {
        return openSection("/messages", "Messages");
    }

    public PortalSectionPage openTemplates() {
        return openSection("/template", "Templates");
    }

    public PortalSectionPage openTransactionHistory() {
        return openSection("/transactions", "Transaction History");
    }

    private PortalSectionPage openSection(String path, String title) {
        followStagingLink(By.cssSelector("a[href='" + path + "']"));
        return new PortalSectionPage(driver, configuration, title);
    }
}
