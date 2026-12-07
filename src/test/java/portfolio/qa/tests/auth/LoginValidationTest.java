package portfolio.qa.tests.auth;

import org.testng.annotations.Test;
import portfolio.qa.browser.StagingBrowserTest;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class LoginValidationTest extends StagingBrowserTest {
    @Test(groups = "staging")
    public void blankCredentialsShowFieldSpecificErrors() {
        login.submit();

        assertEquals(login.emailValidationMessage(), "Please enter a valid email address",
                "Blank email should produce an error associated with the email field.");
        assertEquals(login.passwordValidationMessage(), "Password is required",
                "Blank password should produce an error associated with the password field.");
    }

    @Test(groups = "staging")
    public void malformedEmailTriggersBrowserValidation() {
        login.enterEmail("malformed-email");
        login.enterPassword("SyntheticSample42!");

        login.submit();

        assertTrue(login.hasNativeInvalidEmailMessage(),
                "Chrome should flag the email field and supply a validation message.");
        assertTrue(login.isFormVisible(), "The sign-in form should remain visible with an invalid email.");
    }
}
