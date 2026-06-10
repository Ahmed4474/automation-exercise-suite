package com.aimtech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Represents the /products page and the individual product detail page
 * at /product_details/{id}.
 *
 * Cart flow:
 *   Products list → click "View Product" for product 1 → product detail page
 *   → click "Add to cart" → modal overlay appears → click "View Cart"
 */
public class ProductPage extends BasePage {

    // ── Products list page ───────────────────────────────────────────────────

    // "View Product" link for product #1
    @FindBy(css = "a[href='/product_details/1']")
    private WebElement firstProductViewLink;

    // ── Product detail page ──────────────────────────────────────────────────

    // Product name heading inside .product-information
    @FindBy(xpath = "//div[@class='product-information']//h2")
    private WebElement productName;

    // Price span – confirmed structure: <span><span>Rs. 500</span></span>
    @FindBy(xpath = "//div[@class='product-information']//span/span")
    private WebElement productPrice;

    // "Add to cart" button on the product detail page
    @FindBy(xpath = "//button[contains(@class,'cart') and @type='button']")
    private WebElement addToCartButton;

    // ── "Added to cart" modal overlay ────────────────────────────────────────

    // "View Cart" link inside the modal that appears after adding to cart
    @FindBy(xpath = "//u[text()='View Cart']")
    private WebElement viewCartLink;

    public ProductPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Clicks the "View Product" link for the first product on the list page.
     * Navigates to /product_details/1.
     */
    public void openFirstProduct() {
        scrollAndClick(firstProductViewLink);
    }

    /**
     * Clicks "Add to cart" on the product detail page.
     * This triggers the modal overlay.
     */
    public void clickAddToCart() {
        scrollAndClick(addToCartButton);
    }

    /**
     * Clicks "View Cart" in the modal overlay.
     * Navigates to /view_cart.
     */
    public void clickViewCart() {
        click(viewCartLink);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }
}