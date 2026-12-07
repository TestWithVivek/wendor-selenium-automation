package portfolio.qa.reporting;

import com.aventstack.extentreports.ExtentTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.IConfigurationListener;
import org.testng.IExecutionListener;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.browser.BaseTest;
import portfolio.qa.browser.StagingBrowserTest;
import portfolio.qa.config.ConfigurationReader;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Date;

public final class TestListener
        implements IExecutionListener, ITestListener, IConfigurationListener, IInvokedMethodListener {
    private static final Logger LOG = LoggerFactory.getLogger(TestListener.class);
    private static final String REPORT_ENTRY = "portfolio.qa.report.entry";
    private ReportingUtility reporting;

    @Override
    public void onExecutionStart() {
        reporting = new ReportingUtility(Path.of(System.getProperty("wendor.output", "target/execution")));
    }

    @Override
    public void onExecutionFinish() {
        reporting.write();
    }

    @Override
    public void onTestStart(ITestResult result) {
        entry(result);
        LOG.info("Started {}", testName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        entry(result).pass("Assertions passed.");
        LOG.info("Passed {}", testName(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failure(result);
    }

    @Override
    public void onConfigurationFailure(ITestResult result) {
        failure(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        entry(result).skip("Test skipped. See any preceding configuration failure.");
        LOG.info("Skipped {}", testName(result));
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult result) {
        protectStagingResult(result);
    }

    private void failure(ITestResult result) {
        Throwable cause = result.getThrowable();
        String details = cause == null ? "No failure details were supplied." : cause.toString();
        ExtentTest test = entry(result).fail(details);
        attachScreenshot(result, test);
        LOG.error("Failed {}", testName(result));
    }

    private ExtentTest entry(ITestResult result) {
        ExtentTest test = (ExtentTest) result.getAttribute(REPORT_ENTRY);
        if (test == null) {
            test = reporting.createTest(testName(result));
            test.getModel().setStartTime(new Date(result.getStartMillis()));
            result.setAttribute(REPORT_ENTRY, test);
        }
        test.getModel().setEndTime(new Date(Math.max(result.getStartMillis(), result.getEndMillis())));
        return test;
    }

    private void attachScreenshot(ITestResult result, ExtentTest test) {
        if (!(result.getInstance() instanceof BaseTest browserTest) || browserTest.driver() == null) {
            return;
        }
        if (browserTest instanceof AuthenticatedBrowserTest) {
            return;
        }
        try {
            if (isStaging(result) && !new ConfigurationReader().stagingScreenshots()) {
                return;
            }
            Path image = ScreenshotUtility.capture(browserTest.driver(), reporting.directory(),
                    result.getMethod().getMethodName());
            String relativeImage = reporting.directory().relativize(image).toString().replace('\\', '/');
            test.addScreenCaptureFromPath(relativeImage);
        } catch (IOException | RuntimeException exception) {
            LOG.warn("Screenshot unavailable for {} ({})", testName(result), exception.getClass().getSimpleName());
        }
    }

    private static void protectStagingResult(ITestResult result) {
        Throwable failure = result.getThrowable();
        if (failure == null || !isStaging(result)) {
            return;
        }
        StackTraceElement[] projectFrames = Arrays.stream(failure.getStackTrace())
                .filter(frame -> frame.getClassName().startsWith("portfolio.qa."))
                .toArray(StackTraceElement[]::new);
        String message = failure.getClass().getSimpleName();
        if (projectFrames.length > 0) {
            message += " at " + projectFrames[0];
        }
        RuntimeException sanitized = new RuntimeException(message);
        sanitized.setStackTrace(projectFrames);
        result.setThrowable(sanitized);
    }

    private static boolean isStaging(ITestResult result) {
        return result.getInstance() instanceof StagingBrowserTest;
    }

    private static String testName(ITestResult result) {
        return result.getTestClass().getRealClass().getSimpleName() + "." + result.getMethod().getMethodName();
    }
}
