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

    /**
     * TC-REG-02 (negative) then continues on the same form for TC-REG-01 (positive).
     * No navigation back to Signup/Login between the two stages.
     */
    @Test(description = "TC-REG-02: Registration fails with missing required fields", priority = 1)
    public void testRegistrationFailsWithMissingFields() {
        String uniqueEmail = "ahmed_" + System.currentTimeMillis() + "@mailinator.com";
        String name = ConfigReader.get("valid.name");

        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToSignupLogin();

        SignupLoginPage signupLoginPage = new SignupLoginPage(DriverManager.getDriver());
        signupLoginPage.enterSignupDetails(name, uniqueEmail);
        logCheckpoint("Sign Up — Name and Email entered");

        signupLoginPage.clickSignup();

        RegisterPage registerPage = new RegisterPage(DriverManager.getDriver());
        registerPage.waitForAccountInformationForm();
        logCheckpoint("Account Information page loaded");
        Assert.assertTrue(
                registerPage.isOnAccountInfoPage(),
                "TC-REG-02 FAILED: Account Information form did not appear after Signup."
        );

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
                        + "\" — \"" + ExpectedMessages.missingFieldValidation() + "\" was not shown for Password."
        );
        Assert.assertTrue(
                registerPage.isOnAccountInfoPage(),
                "TC-REG-02 FAILED: User should remain on the Register page."
        );
        logCheckpoint("TC-REG-02 — Missing password validation error");

        TestSession.setRegisteredUser(
                uniqueEmail,
                ConfigReader.get("valid.password"),
                name
        );
    }

    @Test(description = "TC-REG-01: Successful registration with valid data",
            priority = 2,
            dependsOnMethods = "testRegistrationFailsWithMissingFields")
    public void testSuccessfulRegistration() {
        String password = ConfigReader.get("valid.password");
        String name = TestSession.getRegisteredName();

        RegisterPage registerPage = new RegisterPage(DriverManager.getDriver());
        HomePage homePage = new HomePage(DriverManager.getDriver());

        registerPage.enterPassword(password);
        registerPage.clickCreateAccount();

        Assert.assertTrue(
                registerPage.verifyRegistrationCompleted(),
                "TC-REG-01 FAILED: Expected \"" + ExpectedMessages.registrationSuccess()
                        + "\" / \"" + ExpectedMessages.registrationSuccessful() + "\" was not displayed."
        );
        logCheckpoint("TC-REG-01 — Registration success message");

        Assert.assertTrue(
                registerPage.isContinueButtonDisplayed(),
                "TC-REG-01 FAILED: Continue button was not displayed."
        );
        logCheckpoint("TC-REG-01 — Continue button displayed");

        registerPage.clickContinue();

        Assert.assertTrue(
                homePage.isLoggedIn(),
                "TC-REG-01 FAILED: User is not logged in after registration."
        );
        Assert.assertTrue(
                homePage.getLoggedInText().contains(name),
                "TC-REG-01 FAILED: Registered account name is not visible in the header."
        );
    }
}
