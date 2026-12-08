package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import portfolio.qa.config.ConfigurationReader;

public class PortalSectionPage extends StagingPage {
    private static final By TABLE = By.tagName("table");
    private static final By TABLE_ROWS = By.cssSelector("table tbody tr");
    private final By heading;

    PortalSectionPage(WebDriver driver, ConfigurationReader configuration, String title) {
        super(driver, configuration);
        heading = By.xpath("//h1[normalize-space()='" + title + "']");
        visible(heading);
    }

    public String heading() {
        return visible(heading).getText();
    }

    public boolean awaitTable() {
        return visible(TABLE).isDisplayed();
    }

    public boolean awaitButton(String caption) {
        return visible(button(caption)).isDisplayed();
    }

    protected final By button(String caption) {
        return By.xpath("//button[normalize-space()='" + caption + "']");
    }

    protected final void selectTab(String caption) {
        verifyOrigin();
        dismissGuide();
        By tab = By.xpath("//*[@role='tab' and normalize-space()='" + caption + "']");
        click(tab);
        wait.until(ExpectedConditions.attributeToBe(tab, "aria-selected", "true"));
    }

    protected final String selectedTab() {
        return visible(By.cssSelector("[role='tab'][aria-selected='true']")).getText();
    }

    protected final String chooseFilter(String current, String requested) {
        verifyOrigin();
        dismissGuide();
        click(combobox(current));
        click(By.xpath("//*[@role='option' and normalize-space()='" + requested + "']"));
        return visible(combobox(requested)).getText();
    }

    protected final void replaceSearch(By field, String query) {
        verifyOrigin();
        dismissGuide();
        WebElement box = visible(field);
        box.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        if (!query.isEmpty()) {
            box.sendKeys(query);
        }
    }

    protected final String awaitLeafText(String text) {
        return visible(By.xpath("//*[normalize-space()='" + text + "' and not(*)]")).getText();
    }

    public final boolean awaitListRows() {
        return wait.until(browser -> browser.findElements(TABLE_ROWS).stream().anyMatch(WebElement::isDisplayed));
    }

    private By combobox(String label) {
        return By.xpath("//*[@role='combobox' and normalize-space()='" + label + "']");
    }
}
