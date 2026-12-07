package portfolio.qa.browser;

import org.testng.annotations.BeforeMethod;
import portfolio.qa.pages.LoginPage;

import java.net.URI;

public abstract class StagingBrowserTest extends BaseTest {
    protected LoginPage login;

    @Override
    protected final URI initialPage() {
        return configuration.stagingUrl();
    }

    @BeforeMethod(alwaysRun = true)
    public final void openLoginPage() {
        login = new LoginPage(driver(), configuration);
    }
}
