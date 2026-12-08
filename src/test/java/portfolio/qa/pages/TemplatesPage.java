package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class TemplatesPage extends PortalSectionPage {
    private static final By WORKFLOW_SEARCH = By.cssSelector("input[placeholder='Search workflow templates...']");

    TemplatesPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration, "Templates");
    }

    public void openEmails() {
        selectTab("Emails");
    }

    public void openWorkflows() {
        selectTab("Workflows");
    }

    public String currentTab() {
        return selectedTab();
    }

    public boolean awaitWorkflowSearch() {
        return visible(WORKFLOW_SEARCH).isDisplayed();
    }

    public void searchWorkflows(String query) {
        replaceSearch(WORKFLOW_SEARCH, query);
    }

    public String awaitEmptyWorkflowSearchMessage() {
        return awaitLeafText("No matching workflow templates found");
    }

    public PortalSectionPage startWorkflowDraft() {
        verifyOrigin();
        click(button("Create Workflow"));
        return new PortalSectionPage(driver, configuration, "Create Workflow Template");
    }

    public void returnFromUnsavedDraft() {
        verifyOrigin();
        driver.navigate().back();
        awaitWorkflowSearch();
    }
}
