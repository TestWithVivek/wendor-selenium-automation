package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class PackageDraftPage extends StagingPage {
    private static final By HEADING = By.xpath("//*[self::h1 or self::h2][normalize-space()='Create Package']");
    private static final By PACKAGE_NAME = By.name("packageName");

    PackageDraftPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration);
        visible(HEADING);
    }

    public void enterPackageName(String name) {
        verifyOrigin();
        dismissGuide();
        enter(PACKAGE_NAME, name);
    }

    public String packageName() {
        return visible(PACKAGE_NAME).getDomProperty("value");
    }
}
