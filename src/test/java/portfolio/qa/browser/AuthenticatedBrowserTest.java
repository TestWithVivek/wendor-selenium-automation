package portfolio.qa.browser;

import org.openqa.selenium.chromium.HasCdp;
import portfolio.qa.pages.DashboardPage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public abstract class AuthenticatedBrowserTest extends StagingBrowserTest {
    @Override
    protected final void prepareBrowser() throws IOException {
        try (InputStream script = getClass().getResourceAsStream("/staging/read-only-graphql.js")) {
            if (script == null) {
                throw new IllegalStateException("Missing staging GraphQL guard.");
            }
            String source = new String(script.readAllBytes(), StandardCharsets.UTF_8);
            String stagingOrigin = "https://" + configuration.stagingUrl().getHost();
            String preload = source.strip() + "(\"" + stagingOrigin + "\");";
            ((HasCdp) driver()).executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", Map.of("source", preload));
        }
    }

    protected final DashboardPage signIn() {
        return login.signIn(configuration.requireCredentials());
    }
}
