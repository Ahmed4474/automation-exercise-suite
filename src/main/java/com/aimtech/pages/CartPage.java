package com.aimtech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Represents the /view_cart (Shopping Cart) page.
 */
public class CartPage extends BasePage {

    // Product name inside the cart row
    @FindBy(xpath = "//td[@class='cart_description']//h4/a")
    private WebElement cartProductName;

    // Unit price column
    @FindBy(xpath = "//td[@class='cart_price']/p")
    private WebElement cartProductPrice;

    // Quantity button (shows the numeric quantity)
    @FindBy(xpath = "//td[@class='cart_quantity']/button")
    private WebElement cartProductQuantity;

    // ×  delete anchor rendered per cart row
    @FindBy(css = "a.cart_quantity_delete")
    private WebElement deleteButton;

    // Shown after the last item is removed – id="empty_cart"
    @FindBy(id = "empty_cart")
    private WebElement emptyCartMessage;

    public CartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getProductName() {
        return getText(cartProductName);
    }

    public String getProductPrice() {
        return getText(cartProductPrice);
    }

    public String getProductQuantity() {
        return getText(cartProductQuantity);
    }

    /**
     * Clicks the × delete link for the first cart item.
     * After deletion the empty-cart message should become visible.
     */
    public void removeProduct() {
        scrollAndClick(deleteButton);
    }

    public boolean isCartEmpty() {
        return isDisplayed(emptyCartMessage);
    }

    public String getEmptyCartMessageText() {
        return getText(emptyCartMessage);
    }

    /**
     * Verifies the empty-cart state.
     * Task expected: "Your Shopping Cart is empty!"
     */
    public boolean verifyCartEmptyMessage() {
        return isCartEmpty() && getEmptyCartMessageText().toLowerCase().contains("empty");
    }
}