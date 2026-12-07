package portfolio.qa.browser;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import portfolio.qa.config.ConfigurationReader;

import java.io.IOException;
import java.net.URI;

public abstract class BaseTest {
    protected final ConfigurationReader configuration = new ConfigurationReader();
    private WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public final void startBrowser() throws IOException {
        URI destination = initialPage();
        driver = DriverFactory.chrome(configuration.headless());
        DriverFactory.configure(driver);
        prepareBrowser();
        driver.get(destination.toString());
    }

    @AfterMethod(alwaysRun = true)
    public final void closeBrowser() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }

    protected abstract URI initialPage();

    protected void prepareBrowser() throws IOException {
        // Browser suites can register setup before the first page loads.
    }

    public final WebDriver driver() {
        return driver;
    }
}
