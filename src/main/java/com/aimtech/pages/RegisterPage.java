package com.aimtech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/**
 * Account Information form shown after entering Name + Email and clicking Signup.
 * The site transitions into this form in the same flow (URL may show /signup).
 */
public class RegisterPage extends BasePage {

    @FindBy(id = "id_gender1")
    private WebElement titleMr;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "days")
    private WebElement dobDay;

    @FindBy(id = "months")
    private WebElement dobMonth;

    @FindBy(id = "years")
    private WebElement dobYear;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement specialOffersCheckbox;

    @FindBy(id = "first_name")
    private WebElement firstName;

    @FindBy(id = "last_name")
    private WebElement lastName;

    @FindBy(id = "company")
    private WebElement company;

    @FindBy(id = "address1")
    private WebElement address1;

    @FindBy(id = "address2")
    private WebElement address2;

    @FindBy(id = "country")
    private WebElement country;

    @FindBy(id = "state")
    private WebElement state;

    @FindBy(id = "city")
    private WebElement city;

    @FindBy(id = "zipcode")
    private WebElement zipcode;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumber;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(xpath = "//h2[@data-qa='account-created']")
    private WebElement accountCreatedHeader;

    @FindBy(xpath = "//h2[@data-qa='account-created']/following-sibling::p")
    private WebElement accountCreatedMessage;

    @FindBy(xpath = "//a[@data-qa='continue-button']")
    private WebElement continueButton;

    @FindBy(xpath = "//h2[contains(@class,'title') and contains(.,'Enter Account Information')]")
    private WebElement accountInfoHeading;

    public RegisterPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void waitForAccountInformationForm() {
        wait.until(ExpectedConditions.visibilityOf(accountInfoHeading));
        wait.until(ExpectedConditions.visibilityOf(passwordField));
    }

    public boolean isOnAccountInfoPage() {
        return isDisplayed(accountInfoHeading);
    }

    public boolean isAccountCreated() {
        return isDisplayed(accountCreatedHeader);
    }

    public boolean isContinueButtonDisplayed() {
        return isDisplayed(continueButton);
    }

    public String getAccountCreatedHeadingText() {
        return getText(accountCreatedHeader);
    }

    public String getAccountCreatedMessageText() {
        return getText(accountCreatedMessage);
    }

    public boolean isFormStillBlockingSubmission() {
        boolean passwordStillVisible = isDisplayed(passwordField);
        boolean accountCreatedAbsent = !isDisplayedQuickly(accountCreatedHeader);
        boolean stillOnForm = isDisplayedQuickly(accountInfoHeading);
        return passwordStillVisible && accountCreatedAbsent && stillOnForm;
    }

    public boolean isPasswordFieldValidationTriggered() {
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        String validationMessage = getPasswordValidationMessage();
        return validationMessage != null && !validationMessage.isBlank();
    }

    public String getPasswordValidationMessage() {
        return passwordField.getAttribute("validationMessage");
    }

    /**
     * Verifies registration completed successfully.
     * Task expected: "Your registration completed" / "Registration successful".
     * Site displays: "Account Created!" heading and a success confirmation message.
     */
    public boolean verifyRegistrationCompleted() {
        if (!isAccountCreated()) {
            return false;
        }
        String heading = getAccountCreatedHeadingText().toLowerCase();
        String message = getAccountCreatedMessageText().toLowerCase();
        return heading.contains("account created")
                && (message.contains("successfully created") || message.contains("registration"));
    }

    public void fillAllRequiredFields(String password, String day, String month, String year,
                                      String fName, String lName, String comp,
                                      String addr1, String addr2, String ctry,
                                      String st, String cty, String zip, String mobile) {
        fillAllFieldsExceptPassword(day, month, year, fName, lName, comp, addr1, addr2, ctry, st, cty, zip, mobile);
        enterPassword(password);
    }

    public void fillAllFieldsExceptPassword(String day, String month, String year,
                                            String fName, String lName, String comp,
                                            String addr1, String addr2, String ctry,
                                            String st, String cty, String zip, String mobile) {
        scrollAndClick(titleMr);
        new Select(dobDay).selectByValue(day);
        new Select(dobMonth).selectByValue(month);
        new Select(dobYear).selectByValue(year);
        if (!newsletterCheckbox.isSelected()) scrollAndClick(newsletterCheckbox);
        if (!specialOffersCheckbox.isSelected()) scrollAndClick(specialOffersCheckbox);
        type(firstName, fName);
        type(lastName, lName);
        type(company, comp);
        type(address1, addr1);
        type(address2, addr2);
        new Select(country).selectByVisibleText(ctry);
        type(state, st);
        type(city, cty);
        type(zipcode, zip);
        type(mobileNumber, mobile);
    }

    public void enterPassword(String pwd) {
        type(passwordField, pwd);
    }

    public void clickCreateAccount() {
        scrollAndClick(createAccountButton);
    }

    public void clickContinue() {
        scrollAndClick(continueButton);
    }
}
