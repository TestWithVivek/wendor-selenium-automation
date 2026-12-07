package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class PasswordRecoveryPage extends StagingPage {
    private static final String FORM = "form:has(input[name='email']):not(:has(input[name='password']))";
    private static final By HEADING = By.tagName("h1");
    private static final By EMAIL = By.cssSelector(FORM + " input[name='email']");
    private static final By VALID_EMAIL = By.cssSelector(FORM + " input[name='email']:valid");
    private static final By SEND_CODE = By.cssSelector(FORM + " button[type='submit']");
    private static final By BACK_TO_SIGN_IN = By.linkText("Back to Sign in");

    PasswordRecoveryPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration);
        visible(EMAIL);
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public void enterEmail(String email) {
        verifyOrigin();
        enter(EMAIL, email);
    }

    public String enteredEmail() {
        return visible(EMAIL).getDomProperty("value");
    }

    public boolean acceptsEmailFormat() {
        return isVisible(VALID_EMAIL);
    }

    public boolean isSendCodeAvailable() {
        return visible(SEND_CODE).isEnabled();
    }

    public LoginPage returnToSignIn() {
        followStagingLink(BACK_TO_SIGN_IN);
        return new LoginPage(driver, configuration);
    }
}
