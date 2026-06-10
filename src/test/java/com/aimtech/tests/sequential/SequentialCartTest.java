package com.aimtech.tests.sequential;

import com.aimtech.pages.CartPage;
import com.aimtech.pages.HomePage;
import com.aimtech.pages.ProductPage;
import com.aimtech.utils.DriverManager;
import com.aimtech.utils.ExpectedMessages;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SequentialCartTest extends SequentialBaseTest {

    @Test(description = "TC-CART-01: Add a product to the cart",
            dependsOnMethods = "com.aimtech.tests.sequential.SequentialRegistrationTest.testSuccessfulRegistration")
    public void testAddProductToCart() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        Assert.assertTrue(
                homePage.isLoggedIn(),
                "TC-CART-01 FAILED: User should still be logged in from TC-REG-01."
        );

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

    @Test(description = "TC-CART-03: Remove a product from the cart",
            dependsOnMethods = "testAddProductToCart")
    public void testRemoveProductFromCart() {
        CartPage cartPage = new CartPage(DriverManager.getDriver());
        cartPage.removeProduct();

        Assert.assertTrue(
                cartPage.verifyCartEmptyMessage(),
                "TC-CART-03 FAILED: Expected \"" + ExpectedMessages.cartEmpty() + "\" was not displayed."
        );
    }

    @Test(description = "Logout after cart scenarios",
            dependsOnMethods = "testRemoveProductFromCart")
    public void testLogoutAfterCart() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.clickLogout();

        Assert.assertFalse(
                homePage.isLoggedIn(),
                "Logout FAILED: User should not be logged in after logout."
        );
    }
}
