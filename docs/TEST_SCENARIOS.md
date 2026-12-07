# Test scenarios

## Automated staging scenarios

Each scenario uses a new Chrome session against the approved staging origin. The signed-out suite uses synthetic form input and leaves recovery and registration unsubmitted.

| ID | Test method | Action | Expected result |
| --- | --- | --- | --- |
| AUTH-01 | `signedOutVisitorSeesSignInForm` | Open staging root | Sign In heading and the core form controls are visible. |
| AUTH-02 | `passwordVisibilityToggleRevealsAndMasksInput` | Type synthetic text and click the toggle twice | The password starts masked, becomes visible, and returns to a masked state. |
| AUTH-03 | `blankCredentialsShowFieldSpecificErrors` | Submit the empty form | Both fields display the messages associated with their inputs. |
| AUTH-04 | `malformedEmailTriggersBrowserValidation` | Submit malformed email with synthetic password text | Chrome flags the email and the form remains visible. |
| AUTH-05 | `visitorCanRejectOptionalCookiesAndContinueToRecovery` | Reject optional cookies and open recovery | The prompt closes and the recovery form opens. |
| REC-01 | `visitorCanEnterAnEmailOnTheRecoveryForm` | Open recovery and enter a synthetic address | Chrome accepts the address format, the form retains it, and the code button is available. |
| REC-02 | `visitorCanReturnToSignInFromPasswordRecovery` | Follow the link back to sign-in | The sign-in heading and form reappear. |
| REG-01 | `visitorCanOpenTheVendorRegistrationForm` | Open the vendor registration form | The main controls appear and the website field is optional. |
| REG-02 | `registrationRatesAComplexPasswordVeryStrong` | Type a complex synthetic password | The indicator displays Very Strong. |
| REG-03 | `registrationPasswordFieldsCanBeRevealedIndependently` | Toggle each password field and restore masking | Each toggle affects only its associated field. |
| REG-04 | `visitorCanSelectAndClearTheRegistrationAgreement` | Select and clear the agreement | The checkbox state follows both actions. |
| REG-05 | `existingVendorCanReturnToSignInFromRegistration` | Use the existing-account link | The sign-in heading and form reappear. |

## Authenticated staging scenarios

| ID | Test method | Expected result |
| --- | --- | --- |
| SESSION-01 | `validAccountOpensTheDashboard` | Sign-in reaches Dashboard and renders Calendar, Packages, and the summary table. |
| SESSION-02 | `signedInVendorCanReloadTheDashboard` | A reload restores the dashboard and its calendar summary in the same session. |
| SESSION-03 | `confirmedLogoutProtectsTheBookingsPage` | Confirming logout shows sign-in, and visiting Bookings again requires authentication. |
| NAV-01 | `vendorCanOpenTheBookingsList` | Bookings renders its heading and table. |
| NAV-02 | `vendorCanOpenThePackagesList` | Packages renders its heading and table. |
| NAV-03 | `vendorCanOpenCalendarAndSeeTheViewOptions` | Calendar renders Today and its Day, Week, and Month controls. |
| NAV-04 | `vendorCanOpenTheReviewsPage` | The Reviews heading appears. |
| NAV-05 | `vendorCanOpenTheMessagesPage` | The Messages heading appears. |
| NAV-06 | `vendorCanOpenTheTemplatesPage` | The Templates heading appears. |
| NAV-07 | `vendorCanOpenTransactionHistory` | Transaction History renders its heading and table. |

## Framework checks

| Area | Expected result |
| --- | --- |
| Target selection | The staging opt-in is required. Other hosts, HTTP, alternate ports, non-root paths, queries, fragments, and URLs with user information are rejected. |
| Credential configuration | Missing account environment values fail explicitly. Displaying the credential object masks its contents. |
| Synthetic browser interaction | A typed name and selected dropdown option appear in the delayed preview. |
| Screenshot capture | Chrome produces a file with a valid PNG signature. |

## Local validation

On 6 December 2026, `mvn clean test` passed 13 invocations. With staging enabled, `mvn clean test -Pstaging` passed 25, including all 12 staging scenarios listed above. The runs used Java 21 with a Java 17 compilation target, Maven 3.10.0, and headless Chrome 158 on Windows. A separate deliberate failure with synthetic data verified that staging failure messages are redacted in Maven output, Surefire XML, and Extent HTML.

On 7 December 2026, `mvn clean test -Pauthenticated` passed all 35 invocations with zero failures, errors, or skips. The run included 10 authenticated, 12 signed-out staging, and 13 framework checks. It used a 25-second explicit wait timeout. Surefire XML and the Extent HTML report both include all 10 authenticated results.

The public release passed 16 framework checks with `mvn clean test`. These cover the explicit staging URL requirement, rejection of the public portal as a target, and navigation restricted to the configured staging origin.

## Pending exploration

| Candidate | Prerequisite | Expected behavior to confirm |
| --- | --- | --- |
| Invalid password | Authorized account and agreed lockout limits | A controlled wrong-password attempt displays an appropriate error and keeps the user signed out. |
| Search, filtering, and pagination | Verified controls and stable synthetic fixtures | Known rows appear, filter criteria narrow results, and pagination changes the visible results. |
| Required fields, formats, and boundaries | Verified forms and business rules | The application identifies the invalid field and presents the observed validation feedback. |
| Submitting a form that changes records | Explicit authorization, disposable data, and approved cleanup | The approved operation affects only the intended synthetic record and can be verified safely. |
