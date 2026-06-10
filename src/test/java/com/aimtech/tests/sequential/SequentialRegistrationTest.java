package com.aimtech.tests.sequential;

import com.aimtech.pages.HomePage;
import com.aimtech.pages.RegisterPage;
import com.aimtech.pages.SignupLoginPage;
import com.aimtech.utils.ConfigReader;
import com.aimtech.utils.DriverManager;
import com.aimtech.utils.ExpectedMessages;
import com.aimtech.utils.TestSession;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SequentialRegistrationTest extends SequentialBaseTest {

    @Test(description = "TC-REG-02: Registration fails with missing required fields", priority = 1)
    public void testRegistrationFailsWithMissingFields() {
        String uniqueEmail = "sequential_" + System.currentTimeMillis() + "@mailinator.com";
        String name = ConfigReader.get("valid.name");

        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToSignupLogin();

        SignupLoginPage signupLoginPage = new SignupLoginPage(DriverManager.getDriver());
        signupLoginPage.enterSignupDetails(name, uniqueEmail);
        logCheckpoint("TC-REG-02 — Sign Up Name and Email entered");
        signupLoginPage.clickSignup();

        RegisterPage registerPage = new RegisterPage(DriverManager.getDriver());
        registerPage.waitForAccountInformationForm();
        logCheckpoint("TC-REG-02 — Account Information page loaded");

        registerPage.fillAllFieldsExceptPassword(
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
                registerPage.isFormStillBlockingSubmission(),
                "TC-REG-02 FAILED: Expected \"" + ExpectedMessages.registrationFailed()
                        + "\" — account was created despite missing required fields."
        );
        Assert.assertTrue(
                registerPage.isPasswordFieldValidationTriggered(),
                "TC-REG-02 FAILED: Expected \"" + ExpectedMessages.validationErrorAppears()
                        + "\" — \"" + ExpectedMessages.missingFieldValidation() + "\" was not shown."
        );
        Assert.assertTrue(
                registerPage.isOnAccountInfoPage(),
                "TC-REG-02 FAILED: User should remain on the registration page."
        );
        logCheckpoint("TC-REG-02 — Validation error displayed");

        TestSession.setRegisteredUser(uniqueEmail, ConfigReader.get("valid.password"), name);
    }

    @Test(description = "TC-REG-01: Successful registration with valid data",
            priority = 2,
            dependsOnMethods = "testRegistrationFailsWithMissingFields")
    public void testSuccessfulRegistration() {
        String password = TestSession.getRegisteredPassword();
        String email = TestSession.getRegisteredEmail();
        String name = TestSession.getRegisteredName();

        RegisterPage registerPage = new RegisterPage(DriverManager.getDriver());
        Assert.assertTrue(
                registerPage.isOnAccountInfoPage(),
                "TC-REG-01 FAILED: Should continue from the registration form after TC-REG-02."
        );

        registerPage.enterPassword(password);
        registerPage.clickCreateAccount();

        Assert.assertTrue(
                registerPage.verifyRegistrationCompleted(),
                "TC-REG-01 FAILED: Expected \"" + ExpectedMessages.registrationSuccess()
                        + "\" / \"" + ExpectedMessages.registrationSuccessful() + "\" was not displayed."
        );
        logCheckpoint("TC-REG-01 — Registration success message");

        registerPage.clickContinue();

        HomePage homePage = new HomePage(DriverManager.getDriver());
        Assert.assertTrue(
                homePage.isLoggedIn(),
                "TC-REG-01 FAILED: User is not logged in after registration."
        );
        Assert.assertTrue(
                homePage.getLoggedInText().contains(name),
                "TC-REG-01 FAILED: Registered account name is not visible in the header."
        );

        TestSession.setRegisteredUser(email, password, name);
    }
}
