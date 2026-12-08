package portfolio.qa.tests.portal;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.PortalSectionPage;
import portfolio.qa.pages.TemplatesPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class TemplatesWorkflowTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void vendorCanSwitchBetweenWorkflowAndEmailTemplates() {
        TemplatesPage templates = signIn().openTemplates();
        assertTrue(templates.awaitWorkflowSearch(), "The workflow tab should present its search field.");

        templates.openEmails();
        assertEquals(templates.currentTab(), "Emails", "The Emails tab should become active.");
        assertTrue(templates.awaitButton("Create Email"), "The email workspace should present its create control.");

        templates.openWorkflows();
        assertTrue(templates.awaitWorkflowSearch(), "Returning to Workflows should restore its search field.");
    }

    @Test(groups = "authenticated")
    public void clearingWorkflowTemplateSearchRestoresTheList() {
        TemplatesPage templates = signIn().openTemplates();
        assertTrue(templates.awaitListRows(), "The staging account should have workflow templates to search.");

        templates.searchWorkflows("qa-unmatched-workflow-64673");
        assertEquals(templates.awaitEmptyWorkflowSearchMessage(), "No matching workflow templates found",
                "An unmatched template name should show an empty result.");

        templates.searchWorkflows("");
        assertTrue(templates.awaitListRows(), "Clearing the search should restore the workflow list.");
    }

    @Test(groups = "authenticated")
    public void vendorCanOpenAndLeaveAnUnsavedWorkflowDraft() {
        TemplatesPage templates = signIn().openTemplates();

        PortalSectionPage draft = templates.startWorkflowDraft();
        assertEquals(draft.heading(), "Create Workflow Template", "The workflow editor should open.");

        templates.returnFromUnsavedDraft();
        assertTrue(templates.awaitWorkflowSearch(), "Browser Back should return to the workflow list.");
    }
}
