package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class PortalSectionPage extends StagingPage {
    private static final By TABLE = By.tagName("table");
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
        return visible(By.xpath("//button[normalize-space()='" + caption + "']")).isDisplayed();
    }
}
