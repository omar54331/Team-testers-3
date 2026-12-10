package Tests;

import Base.AdminBaseTest;
import Pages.LoginPage;
import Pages.PackagesPage;
import Pages.SubscriptionsPage;
import org.testng.annotations.Test;
import org.testng.Assert;

public class AdminE2ETest extends AdminBaseTest {

    @Test
    public void loginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterEmail("admin@admin.com");
        loginPage.enterPassword("password");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isDashboardDisplayed(), "Admin Dashboard was not displayed after login");
    }

    @Test(dependsOnMethods = "loginTest")
    public void createPackageTest() throws InterruptedException {

        PackagesPage packagesPage = new PackagesPage(driver);

        packagesPage.openPackagesPage();

        packagesPage.clickAddItem();

        packagesPage.enterPackageName("omarpackage1");
        packagesPage.enterAmount("23");
        packagesPage.selectStatus("Active");
        packagesPage.selectBillingCycle("Monthly");
        packagesPage.selectService("Boxing");
        packagesPage.selectService("Yoga");
        packagesPage.clickSubmit();

        Assert.assertTrue(packagesPage.isPackageDisplayed(), "Created Package was not displayed after login");
//        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "createPackageTest")
    public void createSubscriptionTest() throws InterruptedException {

        SubscriptionsPage subscriptionsPage = new SubscriptionsPage(driver);

        subscriptionsPage.openSubscriptionsPage();
        Thread.sleep(2000);
        subscriptionsPage.clickAddItem();

        subscriptionsPage.selectUser("my member (omar)");
        subscriptionsPage.selectPackage("omarpackage1");
        subscriptionsPage.enterInterval("2");

        subscriptionsPage.clickSubmit();
        Thread.sleep(2000);
        subscriptionsPage.clickLogout();
    }
}
