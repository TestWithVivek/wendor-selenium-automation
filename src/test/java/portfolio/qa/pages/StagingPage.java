package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

import java.net.URI;

abstract class StagingPage extends BasePage {
    protected final ConfigurationReader configuration;

    StagingPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration.waitTimeout());
        this.configuration = configuration;
        verifyOrigin();
    }

    protected final void verifyOrigin() {
        configuration.verifyStagingOrigin(driver.getCurrentUrl());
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
