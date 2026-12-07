package portfolio.qa.config;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.expectThrows;

public final class ConfigurationReaderTest {
    private static final String STAGING_FIXTURE = "stage-fixture.wendorapp.com";

    @Test(groups = "fixture")
    public void stagingRequiresExplicitOptIn() {
        ConfigurationReader configuration = new ConfigurationReader(key -> null);

        expectThrows(IllegalStateException.class, configuration::stagingUrl);
    }

    @Test(groups = "fixture")
    public void stagingOptInResolvesToApprovedOrigin() {
        ConfigurationReader configuration = new ConfigurationReader(
                Map.of("WENDOR_ENABLE_STAGING", "true", "WENDOR_BASE_URL", "https://" + STAGING_FIXTURE + ":443")::get);

        assertEquals(configuration.stagingUrl().toString(), "https://" + STAGING_FIXTURE + "/");
    }

    @Test(groups = "fixture")
    public void stagingRequiresAnExplicitUrl() {
        ConfigurationReader configuration = new ConfigurationReader(
                Map.of("WENDOR_ENABLE_STAGING", "true")::get);

        expectThrows(IllegalStateException.class, configuration::stagingUrl);
    }

    @Test(groups = "fixture")
    public void browserMustStayOnTheConfiguredStagingOrigin() {
        ConfigurationReader configuration = new ConfigurationReader(
                Map.of("WENDOR_ENABLE_STAGING", "true", "WENDOR_BASE_URL", "https://" + STAGING_FIXTURE)::get);

        configuration.verifyStagingOrigin("https://" + STAGING_FIXTURE + "/signin");
        expectThrows(IllegalStateException.class,
                () -> configuration.verifyStagingOrigin("https://stage-other.wendorapp.com/signin"));
    }

    @DataProvider
    public Object[][] unsafeDestinations() {
        return new Object[][]{
                {"https://example.invalid/"},
                {"https://vendor.wendorapp.com/"},
                {"http://" + STAGING_FIXTURE + "/"},
                {"https://" + STAGING_FIXTURE + ":8443/"},
                {"https://" + STAGING_FIXTURE + "/?next=elsewhere"},
                {"https://" + STAGING_FIXTURE + "/other"},
                {"https://" + STAGING_FIXTURE + "/#fragment"},
                {"https://" + STAGING_FIXTURE + "@example.invalid/"},
                {"https://example.invalid@" + STAGING_FIXTURE + "/"}
        };
    }

    @Test(groups = "fixture", dataProvider = "unsafeDestinations")
    public void stagingRejectsUnapprovedDestinations(String destination) {
        ConfigurationReader configuration = new ConfigurationReader(
                Map.of("WENDOR_ENABLE_STAGING", "true", "WENDOR_BASE_URL", destination)::get);

        expectThrows(IllegalArgumentException.class, configuration::stagingUrl);
    }

    @Test(groups = "fixture")
    public void credentialConfigurationRequiresTheEnvironmentAndRedactsItsDisplay() {
        ConfigurationReader missing = new ConfigurationReader(key -> null);
        ConfigurationReader configured = new ConfigurationReader(Map.of(
                "WENDOR_TEST_USERNAME", "qa@example.invalid",
                "WENDOR_TEST_PASSWORD", "synthetic-test-value")::get);

        expectThrows(IllegalStateException.class, missing::requireCredentials);
        assertEquals(configured.requireCredentials().toString(), "Credentials[redacted]");
    }
}
