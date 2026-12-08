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
        chooseAccountItem(LOGOUT);
        click(CONFIRM_LOGOUT);
        return new LoginPage(driver, configuration);
    }

    public BookingsPage openBookings() {
        followStagingLink(By.cssSelector("a[href='/booking']"));
        return new BookingsPage(driver, configuration);
    }

    public PackagesPage openPackages() {
        followStagingLink(By.cssSelector("a[href='/package']"));
        return new PackagesPage(driver, configuration);
    }

    public CalendarPage openCalendar() {
        followStagingLink(By.cssSelector("a[href='/calendar']"));
        return new CalendarPage(driver, configuration);
    }

    public PortalSectionPage openReviews() {
        return openSection("/google-reviews", "Reviews");
    }

    public MessagesPage openMessages() {
        followStagingLink(By.cssSelector("a[href='/messages']"));
        return new MessagesPage(driver, configuration);
    }

    public TemplatesPage openTemplates() {
        followStagingLink(By.cssSelector("a[href='/template']"));
        return new TemplatesPage(driver, configuration);
    }

    public TransactionsPage openTransactionHistory() {
        followStagingLink(By.cssSelector("a[href='/transactions']"));
        return new TransactionsPage(driver, configuration);
    }

    public AccountPage openProfile() {
        chooseAccountItem(By.xpath("//*[@role='menuitem' and normalize-space()='Profile']"));
        return new AccountPage(driver, configuration, "Business");
    }

    public AccountPage openSettings() {
        chooseAccountItem(By.xpath("//*[@role='menuitem' and normalize-space()='Settings']"));
        return new AccountPage(driver, configuration, "Mail Settings");
    }

    private void chooseAccountItem(By item) {
        verifyOrigin();
        click(ACCOUNT_MENU);
        click(item);
    }

    private PortalSectionPage openSection(String path, String title) {
        followStagingLink(By.cssSelector("a[href='" + path + "']"));
        return new PortalSectionPage(driver, configuration, title);
    }
}
