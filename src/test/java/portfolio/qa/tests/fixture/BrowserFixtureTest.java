package portfolio.qa.tests.fixture;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import portfolio.qa.browser.BaseTest;
import portfolio.qa.pages.BasePage;
import portfolio.qa.reporting.ScreenshotUtility;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Arrays;
import java.util.Objects;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class BrowserFixtureTest extends BaseTest {
    @Override
    protected URI initialPage() {
        return URI.create(Objects.requireNonNull(getClass().getResource("/fixture/interaction.html")).toExternalForm());
    }

    @Test(groups = "fixture")
    public void pageActionsShowTheSubmittedFixtureSelection() {
        InteractionPage page = new InteractionPage(driver(), configuration.waitTimeout());

        page.preview("Sample vendor", "Second");

        assertEquals(page.previewText(), "Sample vendor / Second",
                "The fixture preview should show the typed name and selected option.");
    }

    @Test(groups = "fixture")
    public void screenshotUtilityWritesAChromePng() throws IOException {
        InteractionPage page = new InteractionPage(driver(), configuration.waitTimeout());
        page.preview("Screenshot sample", "First");
        page.previewText();
        Path output = Path.of(System.getProperty("wendor.output", "target/execution"));

        Path screenshot = ScreenshotUtility.capture(driver(), output, "fixture-capture");

        byte[] png = Files.readAllBytes(screenshot);
        byte[] signature = {(byte) 0x89, 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a};
        assertTrue(png.length > signature.length && Arrays.equals(Arrays.copyOf(png, signature.length), signature),
                "The screenshot should contain a PNG image from Chrome.");
    }

    private static final class InteractionPage extends BasePage {
        private static final By NAME = By.id("sample-name");
        private static final By OPTION = By.id("sample-option");
        private static final By PREVIEW = By.id("preview");
        private static final By RESULT = By.id("result");

        InteractionPage(WebDriver browser, Duration timeout) {
            super(browser, timeout);
        }

        void preview(String name, String option) {
            enter(NAME, name);
            selectByText(OPTION, option);
            scrollIntoView(PREVIEW);
            click(PREVIEW);
        }

        String previewText() {
            wait.until(ExpectedConditions.attributeToBe(RESULT, "data-ready", "true"));
            return visible(RESULT).getText();
        }
    }
}
