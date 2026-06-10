package com.aimtech.tests.sequential;

import com.aimtech.pages.HomePage;
import com.aimtech.pages.SignupLoginPage;
import com.aimtech.utils.ConfigReader;
import com.aimtech.utils.DriverManager;
import com.aimtech.utils.ExpectedMessages;
import com.aimtech.utils.TestSession;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SequentialLoginTest extends SequentialBaseTest {

    @Test(description = "TC-LOG-02: Login fails with invalid credentials",
            dependsOnMethods = "com.aimtech.tests.sequential.SequentialCartTest.testLogoutAfterCart")
    public void testLoginFailsWithInvalidCredentials() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToSignupLogin();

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
                "TC-LOG-02 FAILED: User should not be logged in after invalid credentials."
        );
    }

    @Test(description = "TC-LOG-01: Successful login with valid credentials",
            dependsOnMethods = "testLoginFailsWithInvalidCredentials")
    public void testSuccessfulLogin() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToSignupLogin();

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
