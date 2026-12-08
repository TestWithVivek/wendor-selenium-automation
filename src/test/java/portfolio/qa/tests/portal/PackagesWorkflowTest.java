package portfolio.qa.tests.portal;

import org.testng.annotations.Test;
import portfolio.qa.browser.AuthenticatedBrowserTest;
import portfolio.qa.pages.PackageDraftPage;
import portfolio.qa.pages.PackagesPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public final class PackagesWorkflowTest extends AuthenticatedBrowserTest {
    @Test(groups = "authenticated")
    public void clearingPackageSearchRestoresTheList() {
        PackagesPage packages = signIn().openPackages();
        assertTrue(packages.awaitListRows(), "The staging account should have packages to search.");

        packages.search("qa-unmatched-package-75248");
        assertEquals(packages.awaitEmptySearchMessage(), "No packages found",
                "An unmatched name should show an empty result.");

        packages.search("");
        assertTrue(packages.awaitListRows(), "Clearing the query should bring the packages back.");
    }

    @Test(groups = "authenticated")
    public void vendorCanFilterInstantPackagesAndRestoreAllTypes() {
        PackagesPage packages = signIn().openPackages();

        assertEquals(packages.changePackageType("All Package Type", "Instant"), "Instant",
                "Instant should appear as the active package type.");
        assertEquals(packages.changePackageType("Instant", "All Package Type"), "All Package Type",
                "Restoring all package types should clear the filter.");
    }

    @Test(groups = "authenticated")
    public void vendorCanSwitchBetweenPackagesAndAddOns() {
        PackagesPage packages = signIn().openPackages();

        packages.openAddOns();
        assertEquals(packages.currentTab(), "Add-ons", "The Add-ons catalog should become active.");
        assertTrue(packages.awaitButton("Add New Add-on"), "The Add-ons workspace should show its add control.");

        packages.openPackagesTab();
        assertEquals(packages.currentTab(), "Packages", "Returning should reactivate the Packages catalog.");
        assertTrue(packages.awaitButton("Add New Package"), "The Packages workspace should show its add control.");
    }

    @Test(groups = "authenticated")
    public void vendorCanEnterAPackageNameAndLeaveWithoutSaving() {
        PackagesPage packages = signIn().openPackages();
        PackageDraftPage draft = packages.startPackageDraft();
        String syntheticName = "QA unsaved package draft";

        draft.enterPackageName(syntheticName);
        assertEquals(draft.packageName(), syntheticName, "The draft form should retain the typed name.");

        packages.returnFromUnsavedDraft();
        assertEquals(packages.heading(), "Packages", "Leaving the draft should return to the catalog.");

        packages.search(syntheticName);
        assertEquals(packages.awaitEmptySearchMessage(), "No packages found",
                "The unsaved package should not appear in search results.");
    }
}
