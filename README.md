# Wendor staging UI automation

A Selenium and TestNG portfolio project for the Wendor vendor portal. The default suite uses a synthetic local HTML page to verify the framework. Opt-in staging suites cover the signed-out experience and read-only vendor journeys after authentication.

[Public Wendor Vendor Portal](https://vendor.wendorapp.com/)

## Architecture

```mermaid
flowchart TD
    Maven["Maven Surefire"] --> TestNG["TestNG suites"]
    TestNG --> Tests["Fixture and staging tests"]
    Tests --> Pages["Page Objects"]
    Tests --> BaseTest["BaseTest lifecycle"]
    BaseTest --> Config["Environment and defaults"]
    BaseTest --> Driver["ChromeDriver via Selenium Manager"]
    Pages --> Driver
    Driver --> Fixture["Local HTML fixture"]
    Driver --> Stage["Staging vendor portal"]
    TestNG --> Listener["TestNG listener"]
    Listener --> Report["Extent Spark HTML"]
    Listener --> Screenshots["Failure screenshots"]
```

The TestNG suite runs sequentially with a fresh Chrome profile per browser test. Page objects own locators and explicit waits. Tests own the assertions. Selenium Manager resolves ChromeDriver, which keeps browser setup within Selenium. SLF4J records lifecycle events, and the listener writes execution details and attaches eligible screenshots.

## Technology

| Component | Version |
| --- | --- |
| Java | 17 bytecode target |
| Maven | 3.9+ recommended |
| Selenium WebDriver | 4.54.0 |
| TestNG | 7.11.0 |
| ExtentReports Spark | 5.1.2 |
| SLF4J | 2.0.17 |
| Browser | Chrome, headless by default |

## Project layout

```text
wendor-selenium/
├── .github/workflows/selenium.yml
├── .env.example
├── AI_TESTING_WORKFLOW.md
├── docs/
│   ├── APPLICATION_EXPLORATION.md
│   └── TEST_SCENARIOS.md
├── pom.xml
└── src/test/
    ├── java/portfolio/qa/
    │   ├── browser/       # Browser factory and lifecycle
    │   ├── config/        # Environment settings and configuration tests
    │   ├── pages/         # Page objects for sign-in, registration, and vendor navigation
    │   ├── reporting/     # Listener, HTML report and screenshot utility
    │   └── tests/         # Fixture, signed-out, and authenticated staging scenarios
    └── resources/
        ├── fixture/       # Synthetic HTML for framework validation
        └── framework.properties
```

## Installation and execution

Install JDK 17 or newer, Maven 3.9 or newer, and Chrome. Confirm Java and Maven with `java -version` and `mvn -version`. The first run needs access to Maven Central and Chrome for Testing for dependency and driver resolution. Run these commands from the directory containing `pom.xml`.

```bash
mvn clean test
```

The default run uses the local fixture and validates the configuration, browser interactions, and PNG capture. To include the signed-out staging checks, supply an authorized staging URL and enable the staging profile in the current shell. The public portal link is for readers. Automation rejects the production host.

```powershell
$env:WENDOR_ENABLE_STAGING = 'true'
$env:WENDOR_BASE_URL = Read-Host 'Authorized staging URL'
mvn clean test -Pstaging
Remove-Item Env:WENDOR_ENABLE_STAGING,Env:WENDOR_BASE_URL
```

```bash
read -r -p 'Authorized staging URL: ' staging_url
WENDOR_ENABLE_STAGING=true WENDOR_BASE_URL="$staging_url" mvn clean test -Pstaging
```

Set `WENDOR_HEADLESS=false` in your shell for a visible browser. Use `-Dtest.groups=staging` with the staging opt-in to run only the signed-out staging tests.

### Authenticated staging

Inject `WENDOR_TEST_USERNAME` and `WENDOR_TEST_PASSWORD` from your secret store into the Maven process environment. Use an authorized staging account. With the same staging opt-in, run:

```bash
mvn clean test -Pauthenticated
```

Add `-Dtest.groups=authenticated` to run only the authenticated cases. Add `-Dtest='*WorkflowTest'` to focus on the module workflows. Search comparisons require an authorized account with existing packages, workflow templates, and transactions. The authenticated browser accepts read-only GraphQL fetches and blocks other vendor writes made through `fetch`. Authenticated screenshots are disabled.

## Environment settings

| Variable | Default | Use |
| --- | --- | --- |
| `WENDOR_ENABLE_STAGING` | `false` | Allows browser navigation to staging for the staging group. |
| `WENDOR_BASE_URL` | Unset | An authorized HTTPS staging root. Subsequent navigation must stay on its origin. |
| `WENDOR_HEADLESS` | `true` | Selects headless or visible Chrome. |
| `WENDOR_WAIT_SECONDS` | `12` | Explicit wait timeout from 1 to 120 seconds. |
| `WENDOR_STAGE_SCREENSHOTS` | `false` | Allows local signed-out staging failure screenshots after approval. |
| `WENDOR_TEST_USERNAME` | Unset | Authorized, dedicated account for the authenticated suite. |
| `WENDOR_TEST_PASSWORD` | Unset | Reserved for the dedicated account password. |

Use `.env.example` as a reference for process environment variables. Maven does not load dotenv files. The fixture and signed-out suites run without credentials. The authenticated suite reads its account from the process environment through `ConfigurationReader.requireCredentials()`.

## Coverage

| Suite | Coverage |
| --- | --- |
| Fixture | Staging opt-in, destination checks, credential redaction, explicit waits, text and dropdown interactions, and valid PNG screenshot capture. |
| Signed-out staging | Sign-in controls, password reveal and mask, blank and malformed input validation, optional cookie rejection, recovery navigation and valid email entry, registration navigation, optional website field, password strength, independent visibility toggles, and agreement selection. |
| Authenticated staging | Sign-in, session refresh and logout, seven module navigation checks, booking and package filters, package and transaction search, calendar view and period navigation, payment filters, workflow and email templates, conversation search, and account settings. |
| Unsaved staging workflows | Enter synthetic values and leave booking, package, and calendar forms. Open the workflow template editor and return to the list. |

See [application exploration](docs/APPLICATION_EXPLORATION.md) and the [scenario inventory](docs/TEST_SCENARIOS.md) for observations and test coverage.

## Reports and screenshots

Open `target/execution/index.html` for test names, outcomes, timing, and failure details. TestNG results are also available through Surefire in `target/surefire-reports/`. Failure screenshots, when enabled and when Chrome is still available, are stored under `target/execution/screenshots/` and linked from the HTML report. Staging failure details record the exception type and project source location. Browser exception messages and page content are excluded from staging diagnostics.

Maven cleans `target/` on each `clean test` run. Keep the HTML and screenshots directory together when moving a report. Review local staging images before sharing them. The sample PNG generated during a normal run is from the synthetic fixture.

## GitHub Actions

Pushes, pull requests, and manual dispatches run the fixture suite on Java 17 with headless Chrome. The workflow retains the HTML report and fixture screenshots for seven days. Authorized staging runs use local configuration.

## AI-assisted testing

[AI testing workflow](AI_TESTING_WORKFLOW.md) covers scenario design, locator review, debugging, and the evidence required to mark a test as validated.

## Future enhancements

- Add pagination and booking search comparisons when stable staging fixtures make their effects reproducible.
- Extend review management coverage when the staging account exposes actionable review controls.
- Add synthetic record creation or editing only after the application owner approves a disposable data scope and cleanup procedure.
