# Application exploration

On 6 December 2026, a fresh Chrome session opened the authorized staging root and rendered the signed-out sign-in form. An isolated browser context was used to inspect field associations and exercise client-side validation. That exploratory session blocked non-read network requests. Neither validation check caused an additional blocked request at submission.

| Module | Feature | User action | Observed result | Candidate test | Feasibility |
| --- | --- | --- | --- | --- | --- |
| Sign in | Form | Open the staging root in a fresh browser | Sign In heading, email and password fields, and submit button render | Verify that the core controls are visible | Automated |
| Sign in | Password visibility | Enter synthetic text and click the visibility toggle twice | The password input switches to text and then back to password | Verify the input type at each state | Automated |
| Sign in | Required input | Click Sign In with both fields blank | The email and password fields each expose an associated inline error | Verify both messages and their field associations | Automated |
| Sign in | Email format | Enter malformed email and synthetic text in the password field, then click Sign In | Chrome identifies the email as invalid and the sign-in form remains visible | Verify native validation on the email control | Automated |
| Sign in | Cookie preferences | Reject optional cookies | The prompt closes, the choice persists on reload, and recovery remains accessible | Dismiss the prompt and navigate to recovery | Automated |
| Password recovery | Recovery form | Follow the recovery link and enter a valid synthetic email | The page retains the email, Chrome accepts its format, and the send-code button is available | Verify form entry and availability | Automated through form entry |
| Password recovery | Return navigation | Click Back to Sign in | The sign-in heading and form reappear | Verify return to sign-in | Automated |
| Vendor registration | Registration form | Follow the vendor account link | Email, an optional website field, both password fields, an agreement checkbox, and a submit button appear | Verify the registration form and optional website field | Automated |
| Vendor registration | Password strength | Type a complex synthetic password | The password indicator shows Very Strong | Verify the strength label | Automated |
| Vendor registration | Password visibility | Use the two field-specific toggles | Each control reveals and masks only its associated input | Verify independent toggling | Automated |
| Vendor registration | Agreement selection | Select and clear the agreement | The checkbox changes state on each click | Verify checkbox selection without submitting | Automated |
| Vendor registration | Existing-account navigation | Click Sign In on the registration page | The sign-in heading and form reappear | Verify return to sign-in | Automated |
| Sign in and registration | Policy links | Inspect their displayed labels and destinations | Policy links target a different origin | Link destination checks require authorization for that origin | Observed presence |

The empty form uses application-level validation. A malformed, nonempty email is handled by the browser’s email input validation. Assert the presence of Chrome’s native validation message without matching localized browser text. Inline application errors are associated with fields via `aria-invalid` and `aria-describedby`.

## Authenticated access

The authorized account signed in and landed on Dashboard. The browser inspection captured headings, control states, and the presence of page regions. Access credentials, record values, account details, and authenticated screenshots are excluded from the project.

| Module | User action | Observed result | Automation |
| --- | --- | --- | --- |
| Dashboard | Sign in and reload the landing page | The dashboard, calendar summary, packages summary, and a summary table render. Reload preserves the session. | Dashboard and session refresh checks |
| Bookings | Open Bookings | The heading and list table appear. | Navigation and table visibility |
| Calendar | Open Calendar | Today, Day, Week, and Month controls are available. | Navigation and available controls |
| Packages | Open Packages | The heading and list table appear. | Navigation and table visibility |
| Messages | Open Messages | The page heading appears. | Navigation smoke check |
| Templates | Open Templates | The page heading appears. | Navigation smoke check |
| Reviews | Open Reviews | The page heading appears. | Navigation smoke check |
| Transaction History | Open Transaction History | The heading and history table appear. | Navigation and table visibility |
| Account menu | Open the menu, choose Logout, and confirm Yes | The sign-in form returns. A direct request to Bookings also shows sign-in. | Logout and protected-route check |

The rendered controls under test provided input names, route anchors, headings, and ARIA roles as locator anchors. The observed test IDs in Bookings and Packages belonged to guided-tour controls outside these scenarios. The Packages page adds query parameters after navigation, so the page object waits for the staging path and the test checks the displayed heading and table. Browser exploration blocked GraphQL mutations while inspecting authenticated screens.

Recovery and registration were exercised through navigation and form interaction. Sending a recovery code and submitting the registration form require separate authorization.

## Read-only and unsaved workflows

| Area | Observed workflow | Test scope |
| --- | --- | --- |
| Bookings | Status choices include Booking Confirmed. Add New Booking opens a form with a Partner 1 Name field and Cancel returns to the list. | Select and reset status. Fill a synthetic name without submitting. |
| Calendar | Month, Week, and Day select distinct views. Previous and Next move the displayed period, and Today brings it back. The unavailability dialog includes a description and Cancel. | Change views, round-trip the period, and discard an unsaved description. |
| Packages | Search produces a No packages found message for an unmatched name. Package type includes Instant. Packages and Add-ons are separate tabs. | Verify results recover after clearing, reset the type filter, switch tabs, and leave an unsaved package name. |
| Templates | Workflow search has a distinct no-match message. Workflows and Emails use separate tabs. Create Workflow opens the editor and browser Back returns to the list. | Search and restore the list, switch tabs, and leave the editor before saving. |
| Transaction History | Status includes Paid, methods include Deposit, and date ranges include Last 7 days. Search by client name can return an empty result. | Round-trip each filter and verify clearing search restores the history table. |
| Messages | Conversation search is available and the conversation pane shows No conversation selected. | Type and clear a synthetic query while leaving the pane unselected. |
| Profile and settings | The account menu opens Profile and Settings. Business, Mail, Security, Billing, and Subscription are available as tabs. | Navigate and verify tab state before editing any preferences. |

Booking search did not produce a reproducible result change during exploration, and the account exposed no review action or conversation fixture for exercising those deeper flows. Pagination and role-specific behavior still require an approved, stable dataset. Saved changes, messages, payments, and external integrations require a separately authorized disposable scope.
