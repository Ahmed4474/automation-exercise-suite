package com.aimtech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    @FindBy(css = "a[href='/products']")
    private WebElement productsLink;

    @FindBy(css = "a[href='/view_cart']")
    private WebElement cartLink;

    @FindBy(xpath = "//a[contains(.,'Logged in as')]")
    private WebElement loggedInAsLabel;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void navigateToSignupLogin() {
        scrollAndClick(signupLoginLink);
    }

    public void navigateToProducts() {
        scrollAndClick(productsLink);
    }

    public void navigateToCart() {
        scrollAndClick(cartLink);
    }

    public void clickLogout() {
        scrollAndClick(logoutLink);
    }

    public boolean isLoggedIn() {
        return isDisplayed(loggedInAsLabel);
    }

    public String getLoggedInText() {
        return getText(loggedInAsLabel);
    }
}
