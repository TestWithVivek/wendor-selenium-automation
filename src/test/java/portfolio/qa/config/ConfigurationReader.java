package portfolio.qa.config;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.time.Duration;
import java.util.Locale;
import java.util.Properties;
import java.util.function.Function;

public final class ConfigurationReader {
    private final Function<String, String> environment;
    private final Properties defaults = new Properties();

    public ConfigurationReader() {
        this(System::getenv);
    }

    ConfigurationReader(Function<String, String> environment) {
        this.environment = environment;
        try (InputStream input = ConfigurationReader.class.getResourceAsStream("/framework.properties")) {
            if (input == null) {
                throw new IllegalStateException("Missing framework.properties.");
            }
            defaults.load(input);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read framework.properties.", exception);
        }
    }

    public URI stagingUrl() {
        if (!readFlag("WENDOR_ENABLE_STAGING", "false")) {
            throw new IllegalStateException("Set WENDOR_ENABLE_STAGING=true for staging tests.");
        }
        String value = requireEnvironment("WENDOR_BASE_URL").trim();
        URI configured;
        try {
            configured = URI.create(value);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("WENDOR_BASE_URL must be the approved staging root.");
        }
        String host = configured.getHost();
        if (!isHttpsOrigin(configured) || host == null
                || !host.toLowerCase(Locale.ROOT).matches("stage-[a-z0-9-]+\\.wendorapp\\.com")
                || !configured.getRawPath().matches("/?")
                || configured.getRawQuery() != null || configured.getRawFragment() != null) {
            throw new IllegalArgumentException("WENDOR_BASE_URL must be the approved staging root.");
        }
        return URI.create("https://" + host.toLowerCase(Locale.ROOT) + "/");
    }

    public void verifyStagingOrigin(String browserUrl) {
        URI current = URI.create(browserUrl);
        if (!isHttpsOrigin(current) || !stagingUrl().getHost().equalsIgnoreCase(current.getHost())) {
            throw new IllegalStateException("Chrome left the approved staging origin.");
        }
    }

    public boolean headless() {
        return readFlag("WENDOR_HEADLESS", defaults.getProperty("browser.headless"));
    }

    public Duration waitTimeout() {
        try {
            int seconds = Integer.parseInt(setting("WENDOR_WAIT_SECONDS", "wait.seconds"));
            if (seconds >= 1 && seconds <= 120) {
                return Duration.ofSeconds(seconds);
            }
        } catch (NumberFormatException exception) {
            // Report the setting name without logging the supplied value.
        }
        throw new IllegalArgumentException("WENDOR_WAIT_SECONDS must be an integer from 1 to 120.");
    }

    public boolean stagingScreenshots() {
        return readFlag("WENDOR_STAGE_SCREENSHOTS", "false");
    }

    public Credentials requireCredentials() {
        return new Credentials(requireEnvironment("WENDOR_TEST_USERNAME"),
                requireEnvironment("WENDOR_TEST_PASSWORD"));
    }

    private static boolean isHttpsOrigin(URI uri) {
        return "https".equalsIgnoreCase(uri.getScheme())
                && (uri.getPort() == -1 || uri.getPort() == 443)
                && uri.getRawUserInfo() == null;
    }

    private boolean readFlag(String variable, String defaultValue) {
        String value = environment.apply(variable);
        return switch ((value == null ? defaultValue : value).trim().toLowerCase(Locale.ROOT)) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new IllegalArgumentException(variable + " must be true or false.");
        };
    }

    private String setting(String variable, String property) {
        String value = environment.apply(variable);
        return value == null ? defaults.getProperty(property) : value.trim();
    }

    private String requireEnvironment(String name) {
        String value = environment.apply(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing environment setting " + name + ".");
        }
        return value;
    }

    public record Credentials(String username, String password) {
        @Override
        public String toString() {
            return "Credentials[redacted]";
        }
    }
}
