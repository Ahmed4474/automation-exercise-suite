package com.aimtech.tests;

import com.aimtech.pages.HomePage;
import com.aimtech.pages.RegisterPage;
import com.aimtech.pages.SignupLoginPage;
import com.aimtech.utils.ConfigReader;
import com.aimtech.utils.DriverManager;
import com.aimtech.utils.ExpectedMessages;
import com.aimtech.utils.TestSession;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test(description = "TC-REG-02: Registration fails with missing required fields")
    public void testRegistrationFailsWithMissingFields() {
        String uniqueEmail = "negative_" + System.currentTimeMillis() + "@mailinator.com";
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
    }

    @Test(description = "TC-REG-01: Successful registration with valid data")
    public void testSuccessfulRegistration() {
        String uniqueEmail = "ahmed_" + System.currentTimeMillis() + "@mailinator.com";
        String password = ConfigReader.get("valid.password");
        String name = ConfigReader.get("valid.name");

        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToSignupLogin();

        SignupLoginPage signupLoginPage = new SignupLoginPage(DriverManager.getDriver());
        signupLoginPage.enterSignupDetails(name, uniqueEmail);
        logCheckpoint("TC-REG-01 — Sign Up Name and Email entered");
        signupLoginPage.clickSignup();

        RegisterPage registerPage = new RegisterPage(DriverManager.getDriver());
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
                "TC-REG-01 FAILED: Expected \"" + ExpectedMessages.registrationSuccess()
                        + "\" / \"" + ExpectedMessages.registrationSuccessful() + "\" was not displayed."
        );
        logCheckpoint("TC-REG-01 — Registration success message");

        TestSession.setRegisteredUser(uniqueEmail, password, name);
    }
}
