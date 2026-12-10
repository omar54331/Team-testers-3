
package Tests;

import Base.MemberBaseTest;
import Pages.MemberLoginPage;
import Pages.ProfilePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import javax.swing.plaf.TableHeaderUI;

public class MemberE2ETest extends MemberBaseTest {

    @Test
    public void memberLoginTest() {

        MemberLoginPage loginPage = new MemberLoginPage(driver);

        loginPage.enterEmail("member6@example.com");
        loginPage.enterPassword("password");
        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isHomePageDisplayed(),
                "Member Home Page was not displayed"
        );
    }

    @Test(dependsOnMethods = "memberLoginTest")
    public void updateProfileTest() throws InterruptedException {

        ProfilePage profilePage = new ProfilePage(driver);

        profilePage.openProfile();

        profilePage.clearProfileFields();

        profilePage.fillProfileFields();

        profilePage.saveChanges();
        Thread.sleep(2000);

        Assert.assertTrue(profilePage.isProfileUpdatedSuccessfully(), "Profile update success message was not displayed");

        Assert.assertTrue(profilePage.areProfileFieldsSaved(), "Profile data was not saved after navigating away and returning");
    }

    @Test(dependsOnMethods = "updateProfileTest", alwaysRun = true)
    public void memberSignOutTest() {

        ProfilePage profilePage = new ProfilePage(driver);

        profilePage.signOut();

        Assert.assertTrue(
                profilePage.isLoginPageDisplayed(),
                "Member was not redirected to Login Page after Sign Out"
        );
    }
}
