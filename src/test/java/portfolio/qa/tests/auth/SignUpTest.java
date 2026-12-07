package portfolio.qa.tests.auth;

import org.testng.annotations.Test;
import portfolio.qa.browser.StagingBrowserTest;
import portfolio.qa.pages.LoginPage;
import portfolio.qa.pages.SignUpPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public final class SignUpTest extends StagingBrowserTest {
    @Test(groups = "staging")
    public void visitorCanOpenTheVendorRegistrationForm() {
        SignUpPage signUp = login.openSignUp();

        assertEquals(signUp.heading(), "Create Your Vendor Account", "The registration heading should be visible.");
        assertTrue(signUp.isFormVisible(), "The registration form should show its fields, agreement, and submit control.");
        assertTrue(signUp.isWebsiteOptional(), "The website field should be described and configured as optional.");
    }

    @Test(groups = "staging")
    public void registrationRatesAComplexPasswordVeryStrong() {
        SignUpPage signUp = login.openSignUp();

        signUp.enterPassword("ExampleSynthetic42!");

        assertTrue(signUp.awaitVeryStrongRating(), "A complex synthetic password should receive a Very Strong rating.");
    }

    @Test(groups = "staging")
    public void registrationPasswordFieldsCanBeRevealedIndependently() {
        SignUpPage signUp = login.openSignUp();
        assertTrue(signUp.awaitPasswordTypes("password", "password"), "Both fields should start masked.");

        signUp.togglePasswordVisibility();
        assertTrue(signUp.awaitPasswordTypes("text", "password"), "Only the new password should be visible.");
        signUp.togglePasswordVisibility();

        signUp.toggleConfirmationVisibility();
        assertTrue(signUp.awaitPasswordTypes("password", "text"), "Only the confirmation should be visible.");
        signUp.toggleConfirmationVisibility();
        assertTrue(signUp.awaitPasswordTypes("password", "password"), "Both fields should return to masked.");
    }

    @Test(groups = "staging")
    public void visitorCanSelectAndClearTheRegistrationAgreement() {
        SignUpPage signUp = login.openSignUp();
        assertFalse(signUp.isAgreementSelected(), "The agreement should start unchecked.");

        signUp.toggleAgreement();
        assertTrue(signUp.isAgreementSelected(), "The visitor should be able to select the agreement.");

        signUp.toggleAgreement();
        assertFalse(signUp.isAgreementSelected(), "The visitor should be able to clear the agreement.");
    }

    @Test(groups = "staging")
    public void existingVendorCanReturnToSignInFromRegistration() {
        SignUpPage signUp = login.openSignUp();

        LoginPage signIn = signUp.returnToSignIn();

        assertEquals(signIn.heading(), "Sign In", "The existing-account link should reopen sign-in.");
        assertTrue(signIn.isFormVisible(), "The sign-in form should be visible after leaving registration.");
    }
}
