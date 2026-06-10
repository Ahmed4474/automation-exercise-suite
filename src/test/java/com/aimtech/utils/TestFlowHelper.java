package com.aimtech.utils;

import com.aimtech.pages.HomePage;
import com.aimtech.pages.RegisterPage;
import com.aimtech.pages.SignupLoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

/**
 * Focused setup flows used only by tests that require a registered account.
 */
public final class TestFlowHelper {

    private TestFlowHelper() {
    }

    public static final class RegisteredUser {
        private final String email;
        private final String password;
        private final String name;

        public RegisteredUser(String email, String password, String name) {
            this.email = email;
            this.password = password;
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public String getPassword() {
            return password;
        }

        public String getName() {
            return name;
        }
    }

    /**
     * Registers a fresh user for TC-LOG-01, continues to the logged-in state, then logs out.
     * Returns credentials for the login step in the same test — no cross-test shared state.
     */
    public static RegisteredUser registerUserAndLogoutForLoginTest(WebDriver driver) {
        String uniqueEmail = "login_" + System.currentTimeMillis() + "@mailinator.com";
        String password = ConfigReader.get("valid.password");
        String name = ConfigReader.get("valid.name");

        HomePage homePage = new HomePage(driver);
        homePage.navigateToSignupLogin();

        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        signupLoginPage.enterSignupDetails(name, uniqueEmail);
        signupLoginPage.clickSignup();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForAccountInformationForm();
        registerPage.fillAllRequiredFields(
                password,
                ConfigReader.get("valid.dob.day"),
                ConfigReader.get("valid.dob.month"),
                ConfigReader.get("valid.dob.year"),
                ConfigReader.get("valid.firstName"),
                ConfigReader.get("valid.lastName"),
                ConfigReader.get("valid.company"),
                ConfigReader.get("valid.address1"),
                ConfigReader.get("valid.address2"),
                ConfigReader.get("valid.country"),
                ConfigReader.get("valid.state"),
                ConfigReader.get("valid.city"),
                ConfigReader.get("valid.zipcode"),
                ConfigReader.get("valid.mobile")
        );
        registerPage.clickCreateAccount();

        Assert.assertTrue(
                registerPage.verifyRegistrationCompleted(),
                "TC-LOG-01 setup FAILED: Registration did not complete successfully."
        );

        registerPage.clickContinue();

        Assert.assertTrue(
                homePage.isLoggedIn(),
                "TC-LOG-01 setup FAILED: User is not logged in after registration."
        );

        homePage.clickLogout();

        Assert.assertFalse(
                homePage.isLoggedIn(),
                "TC-LOG-01 setup FAILED: User should be logged out before login validation."
        );

        return new RegisteredUser(uniqueEmail, password, name);
    }
}
