package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import portfolio.qa.config.ConfigurationReader;

public final class CalendarPage extends PortalSectionPage {
    private static final By TOOLBAR_LABEL = By.cssSelector(".rbc-toolbar-label");
    private static final By ACTIVE_VIEW = By.cssSelector(".rbc-toolbar button.rbc-active");
    private static final By NEXT_PERIOD = By.cssSelector(".rbc-toolbar button:has(svg.lucide-chevron-right)");
    private static final By PREVIOUS_PERIOD = By.cssSelector(".rbc-toolbar button:has(svg.lucide-chevron-left)");
    private static final By UNAVAILABILITY_DIALOG =
            By.xpath("//*[@role='dialog'][.//button[normalize-space()='Save']]");
    private static final By CANCEL_UNAVAILABILITY =
            By.xpath("//*[@role='dialog'][.//button[normalize-space()='Save']]//button[normalize-space()='Cancel']");
    private static final By DESCRIPTION = By.cssSelector("[role='dialog'] textarea[name='description']");

    CalendarPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration, "Calendar");
    }

    public void selectView(String name) {
        verifyOrigin();
        click(By.xpath("//*[contains(concat(' ', normalize-space(@class), ' '), ' rbc-toolbar ')]"
                + "//button[normalize-space()='" + name + "']"));
        wait.until(ExpectedConditions.textToBe(ACTIVE_VIEW, name));
    }

    public String selectedView() {
        return visible(ACTIVE_VIEW).getText();
    }

    public String period() {
        return visible(TOOLBAR_LABEL).getText();
    }

    public String nextPeriod() {
        return changePeriod(NEXT_PERIOD);
    }

    public String previousPeriod() {
        return changePeriod(PREVIOUS_PERIOD);
    }

    public void showToday() {
        changePeriod(By.xpath("//button[normalize-space()='Today']"));
    }

    public boolean openUnavailabilityForm() {
        verifyOrigin();
        click(By.xpath("//button[normalize-space()='Add Unavailability']"));
        return visible(UNAVAILABILITY_DIALOG).isDisplayed();
    }

    public boolean cancelUnavailability() {
        click(CANCEL_UNAVAILABILITY);
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(UNAVAILABILITY_DIALOG));
    }

    public void enterUnavailabilityDescription(String description) {
        verifyOrigin();
        enter(DESCRIPTION, description);
    }

    public String unavailabilityDescription() {
        return visible(DESCRIPTION).getDomProperty("value");
    }

    private String changePeriod(By control) {
        verifyOrigin();
        String current = period();
        click(control);
        wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(TOOLBAR_LABEL, current)));
        return period();
    }
}
