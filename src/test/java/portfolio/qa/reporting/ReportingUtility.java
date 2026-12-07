package portfolio.qa.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

final class ReportingUtility {
    private final Path directory;
    private final ExtentReports report = new ExtentReports();

    ReportingUtility(Path directory) {
        this.directory = directory;
        try {
            Files.createDirectories(directory);
        } catch (IOException exception) {
            throw new UncheckedIOException("Could not create the test report directory.", exception);
        }
        ExtentSparkReporter html = new ExtentSparkReporter(directory.resolve("index.html").toString());
        html.config().setDocumentTitle("Wendor UI test execution");
        html.config().setReportName("Wendor UI test execution");
        report.attachReporter(html);
    }

    ExtentTest createTest(String name) {
        return report.createTest(name);
    }

    Path directory() {
        return directory;
    }

    void write() {
        report.flush();
    }
}
