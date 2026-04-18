package com.srm.demoblaze.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.srm.demoblaze.base.BaseTest;
import com.srm.demoblaze.pages.CartPage;

public class CartTests extends BaseTest {

    @Test(description = "Add a product to cart and verify it appears in the Cart page with the correct name and price")
    public void verifySingleProductCanBeAddedToCart() {
        registerAndLoginNewUser();
        ensureCartIsEmpty();
        int expectedPrice = addProductToCartAndReturnPrice("Samsung galaxy s6");

        CartPage cartPage = homePage.goToCart();
        cartPage.waitForProductToAppear("Samsung galaxy s6");

        Assert.assertTrue(cartPage.isProductPresent("Samsung galaxy s6"), "The product was not present in the cart.");
        Assert.assertEquals(cartPage.getProductPrice("Samsung galaxy s6"), expectedPrice,
                "The cart price did not match the product detail price.");
    }

    @Test(description = "Add two products and verify both appear in the cart")
    public void verifyTwoProductsAppearInCart() {
        registerAndLoginNewUser();
        ensureCartIsEmpty();
        addProductToCartAndReturnPrice("Samsung galaxy s6");
        addProductToCartAndReturnPrice("Nokia lumia 1520");

        CartPage cartPage = homePage.goToCart();
        cartPage.waitForProductsCountAtLeast(2);
        List<String> productNames = cartPage.getCartProductNames();

        Assert.assertTrue(productNames.contains("Samsung galaxy s6"), "First product was missing from the cart.");
        Assert.assertTrue(productNames.contains("Nokia lumia 1520"), "Second product was missing from the cart.");
    }

    @Test(description = "Delete one product from the cart and verify it no longer appears")
    public void verifyDeletingAProductRemovesItFromCart() {
        registerAndLoginNewUser();
        ensureCartIsEmpty();
        addProductToCartAndReturnPrice("Samsung galaxy s6");
        addProductToCartAndReturnPrice("Nokia lumia 1520");

        CartPage cartPage = homePage.goToCart();
        cartPage.waitForProductsCountAtLeast(2);
        cartPage.deleteProduct("Samsung galaxy s6");
        cartPage.waitForProductToDisappear("Samsung galaxy s6");

        Assert.assertFalse(cartPage.isProductPresent("Samsung galaxy s6"),
                "Deleted product is still shown in the cart.");
        Assert.assertTrue(cartPage.isProductPresent("Nokia lumia 1520"),
                "The remaining product should still be present in the cart.");
    }

    @Test(description = "Verify the total price in the cart updates correctly after deletion")
    public void verifyCartTotalUpdatesAfterDeletion() {
        registerAndLoginNewUser();
        ensureCartIsEmpty();
        int firstProductPrice = addProductToCartAndReturnPrice("Samsung galaxy s6");
        int secondProductPrice = addProductToCartAndReturnPrice("Nokia lumia 1520");

        CartPage cartPage = homePage.goToCart();
        cartPage.waitForProductsCountAtLeast(2).waitForTotalToBe(firstProductPrice + secondProductPrice);
        Assert.assertEquals(cartPage.getDisplayedTotal(), firstProductPrice + secondProductPrice,
                "Initial cart total did not match the sum of the products.");

        cartPage.deleteProduct("Samsung galaxy s6");
        cartPage.waitForTotalToBe(secondProductPrice);

        Assert.assertEquals(cartPage.getDisplayedTotal(), secondProductPrice,
                "Cart total did not update correctly after deletion.");
    }
}
