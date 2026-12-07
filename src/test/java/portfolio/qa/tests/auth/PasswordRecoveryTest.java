package portfolio.qa.tests.auth;

import org.testng.annotations.Test;
import portfolio.qa.browser.StagingBrowserTest;
import portfolio.qa.pages.LoginPage;
import portfolio.qa.pages.PasswordRecoveryPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class PasswordRecoveryTest extends StagingBrowserTest {
    @Test(groups = "staging")
    public void visitorCanEnterAnEmailOnTheRecoveryForm() {
        PasswordRecoveryPage recovery = login.openPasswordRecovery();
        String syntheticEmail = "qa@example.invalid";

        recovery.enterEmail(syntheticEmail);

        assertEquals(recovery.heading(), "Forgot Password?", "The recovery page should show its heading.");
        assertEquals(recovery.enteredEmail(), syntheticEmail, "The recovery form should retain the email.");
        assertTrue(recovery.acceptsEmailFormat(), "Chrome should accept the format of the synthetic email.");
        assertTrue(recovery.isSendCodeAvailable(), "The send-code control should be available.");
    }

    @Test(groups = "staging")
    public void visitorCanReturnToSignInFromPasswordRecovery() {
        PasswordRecoveryPage recovery = login.openPasswordRecovery();

        LoginPage signIn = recovery.returnToSignIn();

        assertEquals(signIn.heading(), "Sign In", "The return link should reopen sign-in.");
        assertTrue(signIn.isFormVisible(), "The sign-in form should be usable after returning.");
    }
}
