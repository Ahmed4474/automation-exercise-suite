package com.aimtech.tests;

import com.aimtech.pages.CartPage;
import com.aimtech.pages.HomePage;
import com.aimtech.pages.ProductPage;
import com.aimtech.utils.DriverManager;
import com.aimtech.utils.ExpectedMessages;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(description = "TC-CART-01: Add a product to the cart")
    public void testAddProductToCart() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToProducts();

        ProductPage productPage = new ProductPage(DriverManager.getDriver());
        productPage.openFirstProduct();

        String expectedName = productPage.getProductName();
        String expectedPrice = productPage.getProductPrice();

        productPage.clickAddToCart();
        productPage.clickViewCart();

        CartPage cartPage = new CartPage(DriverManager.getDriver());

        Assert.assertEquals(
                cartPage.getProductName(),
                expectedName,
                "TC-CART-01 FAILED: Product name in cart does not match."
        );
        Assert.assertEquals(
                cartPage.getProductPrice(),
                expectedPrice,
                "TC-CART-01 FAILED: Product price in cart does not match."
        );
        Assert.assertEquals(
                cartPage.getProductQuantity(),
                "1",
                "TC-CART-01 FAILED: Product quantity should be 1."
        );
    }

    @Test(description = "TC-CART-03: Remove a product from the cart")
    public void testRemoveProductFromCart() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToProducts();

        ProductPage productPage = new ProductPage(DriverManager.getDriver());
        productPage.openFirstProduct();
        productPage.clickAddToCart();
        productPage.clickViewCart();

        CartPage cartPage = new CartPage(DriverManager.getDriver());
        cartPage.removeProduct();

        Assert.assertTrue(
                cartPage.verifyCartEmptyMessage(),
                "TC-CART-03 FAILED: Expected \"" + ExpectedMessages.cartEmpty() + "\" was not displayed."
        );
    }
}
