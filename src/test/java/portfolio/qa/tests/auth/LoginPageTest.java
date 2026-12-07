package portfolio.qa.tests.auth;

import org.testng.annotations.Test;
import portfolio.qa.browser.StagingBrowserTest;
import portfolio.qa.pages.PasswordRecoveryPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class LoginPageTest extends StagingBrowserTest {
    @Test(groups = "staging")
    public void signedOutVisitorSeesSignInForm() {
        assertEquals(login.heading(), "Sign In", "The signed-out page should show the sign-in heading.");
        assertTrue(login.isFormVisible(), "The email, password, and sign-in controls should be visible.");
    }

    @Test(groups = "staging")
    public void passwordVisibilityToggleRevealsAndMasksInput() {
        login.enterPassword("SyntheticSample42!");
        assertTrue(login.awaitPasswordType("password"), "The password should start masked.");

        login.togglePasswordVisibility();
        assertTrue(login.awaitPasswordType("text"), "The first click should reveal the password.");

        login.togglePasswordVisibility();
        assertTrue(login.awaitPasswordType("password"), "The second click should mask the password again.");
    }

    @Test(groups = "staging")
    public void visitorCanRejectOptionalCookiesAndContinueToRecovery() {
        login.rejectOptionalCookies();

        assertTrue(login.awaitCookiePromptDismissed(), "Rejecting optional cookies should dismiss the prompt.");
        PasswordRecoveryPage recovery = login.openPasswordRecovery();
        assertEquals(recovery.heading(), "Forgot Password?", "Recovery should remain available after rejecting cookies.");
    }
}
