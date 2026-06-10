package com.aimtech.tests;

import com.aimtech.pages.HomePage;
import com.aimtech.pages.SignupLoginPage;
import com.aimtech.utils.ConfigReader;
import com.aimtech.utils.DriverManager;
import com.aimtech.utils.ExpectedMessages;
import com.aimtech.utils.TestSession;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "TC-LOG-02: Login fails with invalid credentials",
            priority = 1,
            dependsOnMethods = "com.aimtech.tests.CartTest.testRemoveProductFromCart")
    public void testLoginFailsWithInvalidCredentials() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.clickLogout();

        SignupLoginPage signupLoginPage = new SignupLoginPage(DriverManager.getDriver());
        signupLoginPage.enterLoginDetails(
                ConfigReader.get("invalid.email"),
                ConfigReader.get("invalid.password")
        );
        signupLoginPage.clickLogin();

        Assert.assertTrue(
                signupLoginPage.isLoginErrorDisplayed(),
                "TC-LOG-02 FAILED: Expected \"" + ExpectedMessages.loginUnsuccessful() + "\" was not displayed."
        );
        Assert.assertFalse(
                homePage.isLoggedIn(),
                "TC-LOG-02 FAILED: User should remain on the Login page and not be logged in."
        );
    }

    @Test(description = "TC-LOG-01: Successful login with valid credentials",
            priority = 2,
            dependsOnMethods = "testLoginFailsWithInvalidCredentials")
    public void testSuccessfulLogin() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        SignupLoginPage signupLoginPage = new SignupLoginPage(DriverManager.getDriver());

        signupLoginPage.enterLoginDetails(
                TestSession.getRegisteredEmail(),
                TestSession.getRegisteredPassword()
        );
        signupLoginPage.clickLogin();

        Assert.assertTrue(
                homePage.isLoggedIn(),
                "TC-LOG-01 FAILED: User is not logged in after valid login."
        );
        Assert.assertTrue(
                homePage.getLoggedInText().contains(TestSession.getRegisteredName()),
                "TC-LOG-01 FAILED: Account name is not visible in the header."
        );
    }
}
