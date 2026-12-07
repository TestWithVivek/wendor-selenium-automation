package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class SignUpPage extends StagingPage {
    private static final String FORM = "form:has(input[name='confirmPassword'])";
    private static final By HEADING = By.tagName("h1");
    private static final By EMAIL = By.cssSelector(FORM + " input[name='email']");
    private static final By WEBSITE = By.cssSelector(FORM + " input[name='website']");
    private static final By PASSWORD = By.cssSelector(FORM + " input[name='password']");
    private static final By CONFIRM_PASSWORD = By.cssSelector(FORM + " input[name='confirmPassword']");
    private static final By AGREEMENT = By.cssSelector(FORM + " button[role='checkbox']");
    private static final By PASSWORD_TOGGLE = By.cssSelector(
            FORM + " div:has(> div > input[name='password']) button[type='button']");
    private static final By CONFIRM_PASSWORD_TOGGLE = By.cssSelector(
            FORM + " div:has(> div > input[name='confirmPassword']) button[type='button']");
    private static final By SUBMIT = By.cssSelector(FORM + " button[type='submit']");
    private static final By SIGN_IN = By.linkText("Sign In");
    private static final By VERY_STRONG = By.xpath(
            "//form[.//input[@name='confirmPassword']]//span[normalize-space()='Very Strong' and not(*)]");

    SignUpPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration);
        visible(CONFIRM_PASSWORD);
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public boolean isFormVisible() {
        return isVisible(EMAIL) && isVisible(WEBSITE) && isVisible(PASSWORD)
                && isVisible(CONFIRM_PASSWORD) && isVisible(AGREEMENT) && isVisible(SUBMIT);
    }

    public boolean isWebsiteOptional() {
        return !Boolean.parseBoolean(visible(WEBSITE).getDomProperty("required"))
                && "Website URL (Optional)".equals(visible(WEBSITE).getAccessibleName());
    }

    public void enterPassword(String password) {
        verifyOrigin();
        enter(PASSWORD, password);
    }

    public boolean awaitVeryStrongRating() {
        return visible(VERY_STRONG).isDisplayed();
    }

    public void togglePasswordVisibility() {
        verifyOrigin();
        click(PASSWORD_TOGGLE);
    }

    public void toggleConfirmationVisibility() {
        verifyOrigin();
        click(CONFIRM_PASSWORD_TOGGLE);
    }

    public boolean awaitPasswordTypes(String passwordType, String confirmationType) {
        return wait.until(browser -> passwordType.equals(browser.findElement(PASSWORD).getDomProperty("type"))
                && confirmationType.equals(browser.findElement(CONFIRM_PASSWORD).getDomProperty("type")));
    }

    public void toggleAgreement() {
        verifyOrigin();
        click(AGREEMENT);
    }

    public boolean isAgreementSelected() {
        return "true".equals(visible(AGREEMENT).getDomAttribute("aria-checked"));
    }

    public LoginPage returnToSignIn() {
        followStagingLink(SIGN_IN);
        return new LoginPage(driver, configuration);
    }
}
