package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class MessagesPage extends PortalSectionPage {
    private static final By SEARCH = By.cssSelector("input[placeholder='Search conversations...']");

    MessagesPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration, "Messages");
    }

    public void searchConversations(String query) {
        replaceSearch(SEARCH, query);
    }

    public String searchQuery() {
        return visible(SEARCH).getDomProperty("value");
    }

    public String awaitUnselectedConversationMessage() {
        return awaitLeafText("No conversation selected");
    }
}
