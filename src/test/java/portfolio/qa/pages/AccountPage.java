package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import portfolio.qa.config.ConfigurationReader;

public final class AccountPage extends StagingPage {
    private static final By SELECTED_TAB = By.cssSelector("[role='tab'][aria-selected='true']");

    AccountPage(WebDriver driver, ConfigurationReader configuration, String visibleTab) {
        super(driver, configuration);
        visible(tab(visibleTab));
    }

    public void selectTab(String label) {
        verifyOrigin();
        dismissGuide();
        click(tab(label));
        wait.until(ExpectedConditions.attributeToBe(tab(label), "aria-selected", "true"));
    }

    public String selectedTab() {
        return visible(SELECTED_TAB).getText();
    }

    public boolean awaitSection(String label) {
        return visible(By.xpath("//h3[normalize-space()='" + label + "']")).isDisplayed();
    }

    private By tab(String label) {
        return By.xpath("//*[@role='tab' and normalize-space()='" + label + "']");
    }
}
