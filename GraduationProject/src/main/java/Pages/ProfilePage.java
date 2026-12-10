
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "a[href='/profile']")
    WebElement profileLink;

    @FindBy(css = "input[type='tel']")
    WebElement contactNumberField;

    @FindBy(xpath = "//input[@placeholder='123 Main Street']")
    WebElement addressField;

    @FindBy(xpath = "//input[@placeholder='City']")
    WebElement cityField;

    @FindBy(xpath = "//input[@placeholder='State']")
    WebElement stateField;

    @FindBy(xpath = "//input[@placeholder='Country']")
    WebElement countryField;

    @FindBy(xpath = "//input[@placeholder='00000']")
    WebElement postcodeField;

    @FindBy(xpath = "//button[normalize-space()='Save Changes']")
    WebElement saveChangesButton;

    @FindBy(css = "div.variant-filled-success div.text-base")
    WebElement successMessage;

    @FindBy(xpath = "//button[normalize-space()='Sign Out']")
    WebElement signOutButton;

    @FindBy(css = "a[href='/']")
    WebElement homeLink;

    public void openProfile() {
        click(profileLink);
    }

    public void clearProfileFields() {
        type(contactNumberField, "");
        type(addressField, "");

        scrollToElement(cityField);

        type(cityField, "");
        type(stateField, "");
        type(countryField, "");
        type(postcodeField, "");
    }

    public void fillProfileFields() {
        type(contactNumberField, "+201001234567");
        type(addressField, "123 Main Street");

        scrollToElement(cityField);

        type(cityField, "Tanta");
        type(stateField, "Gharbia");
        type(countryField, "Egypt");
        type(postcodeField, "31511");

        scrollToElement(saveChangesButton);
    }

    public void saveChanges() {
        click(saveChangesButton);
    }

    public boolean isProfileUpdatedSuccessfully() {
        return wait.until(
                ExpectedConditions.visibilityOf(successMessage)
        ).getText().equals("Profile updated successfully.");
    }


    public boolean areProfileFieldsSaved() {

        // Go to Home Page
        click(homeLink);

        // Wait for Home Page
        wait.until(
                ExpectedConditions.visibilityOf(profileLink)
        );

        // Open Profile again
        click(profileLink);

        // Wait for Profile fields
        wait.until(
                ExpectedConditions.visibilityOf(contactNumberField)
        );

        // Verify saved data
        return contactNumberField.getDomProperty("value").equals("+201001234567")
                && addressField.getDomProperty("value").equals("123 Main Street")
                && cityField.getDomProperty("value").equals("Tanta")
                && stateField.getDomProperty("value").equals("Gharbia")
                && countryField.getDomProperty("value").equals("Egypt")
                && postcodeField.getDomProperty("value").equals("31511");
    }


    public void signOut() {
        scrollToElement(signOutButton);
        click(signOutButton);
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(
                ExpectedConditions.urlContains("/login")
        );
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element
        );
    }
}
