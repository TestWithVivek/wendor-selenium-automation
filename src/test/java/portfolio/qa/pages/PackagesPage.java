package portfolio.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.config.ConfigurationReader;

public final class PackagesPage extends PortalSectionPage {
    private static final By SEARCH = By.cssSelector("input[placeholder='Search by Package Name']");
    private final String catalogUrl;

    PackagesPage(WebDriver driver, ConfigurationReader configuration) {
        super(driver, configuration, "Packages");
        catalogUrl = driver.getCurrentUrl();
        configuration.verifyStagingOrigin(catalogUrl);
    }

    public void search(String query) {
        replaceSearch(SEARCH, query);
    }

    public String awaitEmptySearchMessage() {
        return awaitLeafText("No packages found");
    }

    public String changePackageType(String current, String requested) {
        return chooseFilter(current, requested);
    }

    public void openAddOns() {
        selectTab("Add-ons");
    }

    public void openPackagesTab() {
        selectTab("Packages");
    }

    public String currentTab() {
        return selectedTab();
    }

    public PackageDraftPage startPackageDraft() {
        verifyOrigin();
        dismissGuide();
        click(button("Add New Package"));
        return new PackageDraftPage(driver, configuration);
    }

    public void returnFromUnsavedDraft() {
        verifyOrigin();
        driver.get(catalogUrl);
        visible(SEARCH);
    }
}
