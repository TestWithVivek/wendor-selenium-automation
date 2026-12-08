package portfolio.qa.tests.portal;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.MessagesPage;

import static org.testng.Assert.assertEquals;

public final class MessagesWorkflowTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void vendorCanClearConversationSearchWithoutOpeningAThread() {
        MessagesPage messages = signIn().openMessages();
        String query = "qa-unmatched-conversation-64673";

        messages.searchConversations(query);
        assertEquals(messages.searchQuery(), query, "The search box should retain the entered query.");
        assertEquals(messages.awaitUnselectedConversationMessage(), "No conversation selected",
                "Searching should leave the conversation pane unselected.");

        messages.searchConversations("");
        assertEquals(messages.searchQuery(), "", "Clearing the query should reset the search box.");
        assertEquals(messages.awaitUnselectedConversationMessage(), "No conversation selected",
                "Clearing the search should keep the conversation pane unselected.");
    }
}
