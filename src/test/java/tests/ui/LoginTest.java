package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validateSuccessfulLogin() {

        LoginPage loginPage = new LoginPage();

        loginPage.openApplication();

        loginPage.login(
                "practice@expandtesting.com",
                "SuperSecretPassword!"
        );

        Assert.assertTrue(
                loginPage.isDashboardDisplayed(),
                "Dashboard is not displayed after login"
        );
    }
}