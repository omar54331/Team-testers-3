package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MemberLoginPage extends BasePage {

    public MemberLoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(name = "email")
    WebElement emailField;

    @FindBy(name = "password")
    WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;

    @FindBy(css = "a[href='/']")
    WebElement homeLink;


    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public boolean isHomePageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOf(homeLink)
        ).isDisplayed();
    }
}