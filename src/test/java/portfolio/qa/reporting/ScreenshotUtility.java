package portfolio.qa.reporting;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public final class ScreenshotUtility {
    private ScreenshotUtility() {
    }

    public static Path capture(WebDriver driver, Path reportDirectory, String testName) throws IOException {
        Path directory = Files.createDirectories(reportDirectory.resolve("screenshots"));
        String safeName = testName.replaceAll("[^a-zA-Z0-9._-]", "_");
        Path image = directory.resolve(safeName + "-" + UUID.randomUUID() + ".png");
        byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        return Files.write(image, png);
    }
}
