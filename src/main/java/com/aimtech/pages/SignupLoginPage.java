package com.aimtech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Signup / Login page at /login.
 * New users enter Name + Email here; clicking Signup transitions into the
 * Account Information form in the same flow.
 */
public class SignupLoginPage extends BasePage {

    // ── New User Signup section ──────────────────────────────────────────────
    @FindBy(xpath = "//input[@data-qa='signup-name']")
    private WebElement signupName;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement signupEmail;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signupButton;

    // ── Login section ────────────────────────────────────────────────────────
    @FindBy(xpath = "//input[@data-qa='login-email']")
    private WebElement loginEmail;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    private WebElement loginPassword;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    private WebElement loginButton;

    // Error shown when login credentials are incorrect
    @FindBy(xpath = "//p[contains(text(),'Your email or password is incorrect')]")
    private WebElement loginErrorMessage;

    public SignupLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // ── Signup actions ───────────────────────────────────────────────────────

    public void enterSignupDetails(String name, String email) {
        type(signupName, name);
        type(signupEmail, email);
    }

    public void clickSignup() {
        click(signupButton);
    }

    // ── Login actions ────────────────────────────────────────────────────────

    public void enterLoginDetails(String email, String password) {
        type(loginEmail, email);
        type(loginPassword, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public boolean isLoginErrorDisplayed() {
        return isDisplayed(loginErrorMessage);
    }

    public String getLoginErrorText() {
        return getText(loginErrorMessage);
    }
}