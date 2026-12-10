package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class SubscriptionsPage extends BasePage {

    public SubscriptionsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "#sidebar-left a[href='/subscriptions']")
    WebElement subscriptionsLink;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Add Item']")
    WebElement addItemButton;

    @FindBy(xpath = "//label[.//span[normalize-space()='User']]//input[@placeholder='Please select']")
    WebElement userDropdown;

    @FindBy(xpath = "//label[.//span[normalize-space()='Package']]//input[@placeholder='Please select']")
    WebElement packageDropdown;

    @FindBy(name = "interval")
    WebElement intervalField;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Submit']")
    WebElement submitButton;

    @FindBy(css = "#sidebar-left a[href='/logout']")
    WebElement logoutLink;


    public void openSubscriptionsPage() {
        click(subscriptionsLink);
    }


    public void clickAddItem() {
        click(addItemButton);
    }

    public void selectUser(String user) {
        click(userDropdown);

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space()='" + user + "']"))
        );

        click(option);
    }

    public void selectPackage(String packageName) {
        click(packageDropdown);

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space()='" + packageName + "']"))
        );

        click(option);
    }

    public void enterInterval(String interval) {
        type(intervalField, interval);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public void clickLogout() {
        click(logoutLink);
    }


}