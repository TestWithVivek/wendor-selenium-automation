package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import portfolio.qa.config.ConfigurationReader;

import java.util.Arrays;
import java.util.stream.Collectors;

public final class LoginPage extends StagingPage {
    private static final String FORM = "form:has(input[name='password']):not(:has(input[name='confirmPassword']))";
    private static final By HEADING = By.tagName("h1");
    private static final By EMAIL = By.cssSelector(FORM + " input[name='email']");
    private static final By PASSWORD = By.cssSelector(FORM + " input[name='password']");
    private static final By TOGGLE = By.cssSelector(FORM + " button[type='button']");
    private static final By SUBMIT = By.cssSelector(FORM + " button[type='submit']");
    private static final By INVALID_EMAIL = By.cssSelector(FORM + " input[name='email']:invalid");
    private static final By RECOVERY = By.linkText("Forgot Password?");
    private static final By SIGN_UP = By.linkText("Create your vendor account");
    private static final By REJECT_OPTIONAL_COOKIES =
            By.xpath("//button[normalize-space()='Reject']");

    public LoginPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration);
        wait.ignoring(StaleElementReferenceException.class);
        visible(EMAIL);
        visible(PASSWORD);
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public boolean isFormVisible() {
        return isVisible(EMAIL) && isVisible(PASSWORD) && isVisible(SUBMIT);
    }

    public void enterEmail(String email) {
        verifyOrigin();
        enter(EMAIL, email);
    }

    public void enterPassword(String password) {
        verifyOrigin();
        enter(PASSWORD, password);
    }

    public void submit() {
        verifyOrigin();
        click(SUBMIT);
    }

    public DashboardPage signIn(ConfigurationReader.Credentials credentials) {
        enterEmail(credentials.username());
        enterPassword(credentials.password());
        submit();
        return new DashboardPage(driver, configuration);
    }

    public LoginPage requestProtectedBookingsPage() {
        verifyOrigin();
        driver.get(configuration.stagingUrl().resolve("booking").toString());
        return new LoginPage(driver, configuration);
    }

    public void togglePasswordVisibility() {
        verifyOrigin();
        click(TOGGLE);
    }

    public boolean awaitPasswordType(String type) {
        return wait.until(browser -> type.equals(browser.findElement(PASSWORD).getDomProperty("type")));
    }

    public String emailValidationMessage() {
        return awaitFieldError(EMAIL);
    }

    public String passwordValidationMessage() {
        return awaitFieldError(PASSWORD);
    }

    public boolean hasNativeInvalidEmailMessage() {
        return !visible(INVALID_EMAIL).getDomProperty("validationMessage").isBlank();
    }

    public PasswordRecoveryPage openPasswordRecovery() {
        followStagingLink(RECOVERY);
        return new PasswordRecoveryPage(driver, configuration);
    }

    public SignUpPage openSignUp() {
        followStagingLink(SIGN_UP);
        return new SignUpPage(driver, configuration);
    }

    public void rejectOptionalCookies() {
        verifyOrigin();
        click(REJECT_OPTIONAL_COOKIES);
    }

    public boolean awaitCookiePromptDismissed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(REJECT_OPTIONAL_COOKIES));
    }

    private String awaitFieldError(By field) {
        return wait.until(browser -> {
            WebElement input = browser.findElement(field);
            String descriptions = input.getDomAttribute("aria-describedby");
            if (!"true".equals(input.getDomAttribute("aria-invalid")) || descriptions == null) {
                return null;
            }
            String message = Arrays.stream(descriptions.trim().split("\\s+"))
                    .filter(id -> !id.isEmpty())
                    .<WebElement>flatMap(id -> browser.findElements(By.id(id)).stream())
                    .filter(WebElement::isDisplayed)
                    .map(WebElement::getText)
                    .filter(text -> !text.isBlank())
                    .collect(Collectors.joining(" "));
            return message.isEmpty() ? null : message;
        });
    }
}
