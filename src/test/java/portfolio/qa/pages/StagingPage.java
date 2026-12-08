package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import portfolio.qa.config.ConfigurationReader;

import java.net.URI;

abstract class StagingPage extends BasePage {
    private static final By GUIDE_OVERLAY = By.cssSelector("[data-test-id='overlay']");
    private static final By SKIP_GUIDE = By.xpath(
            "//*[@role='button' or self::button][@aria-label='Skip' or @title='Skip' or normalize-space()='Skip']");
    protected final ConfigurationReader configuration;

    StagingPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration.waitTimeout());
        this.configuration = configuration;
        verifyOrigin();
    }

    protected final void verifyOrigin() {
        configuration.verifyStagingOrigin(driver.getCurrentUrl());
    }

    protected final void dismissGuide() {
        if (isVisible(GUIDE_OVERLAY)) {
            click(SKIP_GUIDE);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(GUIDE_OVERLAY));
        }
    }

    protected final void followStagingLink(By locator) {
        verifyOrigin();
        URI destination = URI.create(visible(locator).getDomProperty("href"));
        configuration.verifyStagingOrigin(destination.toString());
        click(locator);
        wait.until(browser -> {
            URI current = URI.create(browser.getCurrentUrl());
            configuration.verifyStagingOrigin(current.toString());
            return destination.getRawPath().equals(current.getRawPath())
                    && (destination.getRawQuery() == null || destination.getRawQuery().equals(current.getRawQuery()))
                    && (destination.getRawFragment() == null
                        || destination.getRawFragment().equals(current.getRawFragment()));
        });
    }
}
