package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class TransactionsPage extends PortalSectionPage {
    private static final By SEARCH = By.cssSelector("input[placeholder='Search by client name']");

    TransactionsPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration, "Transaction History");
    }

    public String changeStatus(String current, String requested) {
        return chooseFilter(current, requested);
    }

    public String changeDateRange(String current, String requested) {
        return chooseFilter(current, requested);
    }

    public String changePaymentMethod(String current, String requested) {
        return chooseFilter(current, requested);
    }

    public void searchByClientName(String query) {
        replaceSearch(SEARCH, query);
    }

    public String awaitEmptySearchMessage() {
        return awaitLeafText("No transactions found");
    }
}
