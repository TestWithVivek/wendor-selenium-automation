package portfolio.qa.tests.portal;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.TransactionsPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class TransactionsWorkflowTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void vendorCanFilterPaidTransactionsAndRestoreAllStatuses() {
        TransactionsPage transactions = signIn().openTransactionHistory();

        assertEquals(transactions.changeStatus("All Status", "Paid"), "Paid",
                "The status filter should show Paid.");
        assertEquals(transactions.changeStatus("Paid", "All Status"), "All Status",
                "Restoring all statuses should clear the Paid selection.");
    }

    @Test(groups = "authenticated")
    public void vendorCanChangeTheTransactionDateRange() {
        TransactionsPage transactions = signIn().openTransactionHistory();

        assertEquals(transactions.changeDateRange("Last 30 days", "Last 7 days"), "Last 7 days",
                "The history range should show the selected week.");
        assertEquals(transactions.changeDateRange("Last 7 days", "Last 30 days"), "Last 30 days",
                "The vendor should be able to restore the monthly range.");
    }

    @Test(groups = "authenticated")
    public void vendorCanFilterDepositPaymentsAndRestoreAllMethods() {
        TransactionsPage transactions = signIn().openTransactionHistory();

        assertEquals(transactions.changePaymentMethod("All Methods", "Deposit"), "Deposit",
                "The method filter should show Deposit.");
        assertEquals(transactions.changePaymentMethod("Deposit", "All Methods"), "All Methods",
                "Restoring all methods should remove the deposit filter.");
    }

    @Test(groups = "authenticated")
    public void clearingTransactionSearchRestoresTheHistory() {
        TransactionsPage transactions = signIn().openTransactionHistory();
        assertTrue(transactions.awaitListRows(), "The staging account should have transactions to search.");

        transactions.searchByClientName("qa-unmatched-client-64673");
        assertEquals(transactions.awaitEmptySearchMessage(), "No transactions found",
                "An unmatched client name should show an empty result.");

        transactions.searchByClientName("");
        assertTrue(transactions.awaitListRows(), "Clearing the search should restore the history table.");
    }
}
