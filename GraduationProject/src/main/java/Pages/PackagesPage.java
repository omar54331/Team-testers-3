
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;

public class PackagesPage extends BasePage {

    public PackagesPage(WebDriver driver) {
        super(driver);
    }

    // Packages sidebar
    @FindBy(css = "#sidebar-left a[href='/packages']")
    WebElement packagesLink;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Add Item']")
    WebElement addItemButton;

    // Package fields
    @FindBy(name = "name")
    WebElement nameField;

    @FindBy(name = "amount")
    WebElement amountField;

    @FindBy(name = "status")
    WebElement statusDropdown;

    // Billing Cycle dropdown
    @FindBy(xpath = "//label[.//span[normalize-space()='Billing Cycle']]//div[contains(@class,'svelte-select')]")
    WebElement billingCycleDropdown;

    // Services dropdown
    @FindBy(xpath = "//label[.//span[normalize-space()='Services']]//div[contains(@class,'svelte-select')]")
    WebElement servicesDropdown;

    // Submit button
    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Submit']")
    WebElement submitButton;


    @FindBy(xpath = "//a[normalize-space()='omarpackage1']")
    public WebElement createdPackage;


    // Open Packages page
    public void openPackagesPage() {
        click(packagesLink);
    }

    public void clickAddItem() {
        click(addItemButton);
    }

    // Enter package name
    public void enterPackageName(String name) {
        type(nameField, name);
    }

    // Enter package amount
    public void enterAmount(String amount) {
        type(amountField, amount);
    }

    // Select package status
    public void selectStatus(String status) {
        new Select(statusDropdown).selectByVisibleText(status);
    }

    // Select Billing Cycle
    public void selectBillingCycle(String cycle) {
        click(billingCycleDropdown);

        WebElement option = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .elementToBeClickable(
                                By.xpath("//*[normalize-space()='" + cycle + "']")
                        )
        );

        click(option);
    }

    // Select Services
    public void selectService(String service) {
        click(servicesDropdown);

        WebElement option = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .elementToBeClickable(
                                By.xpath("//*[normalize-space()='" + service + "']")
                        )
        );


        click(option);
    }

    // Submit package
    public void clickSubmit() {
        click(submitButton);
    }

    public boolean isPackageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(createdPackage)).isDisplayed();
    }
}
