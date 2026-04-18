package com.srm.demoblaze.tests;

import java.util.List;
import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.srm.demoblaze.base.BaseTest;
import com.srm.demoblaze.pages.ProductDetailPage;

public class ProductBrowseTests extends BaseTest {

    private static final Set<String> PHONE_PRODUCTS = Set.of(
            "Samsung galaxy s6",
            "Nokia lumia 1520",
            "Nexus 6",
            "Samsung galaxy s7",
            "Iphone 6 32gb",
            "Sony xperia z5",
            "HTC One M9");

    private static final Set<String> LAPTOP_PRODUCTS = Set.of(
            "Sony vaio i5",
            "Sony vaio i7",
            "MacBook air",
            "Dell i7 8gb",
            "2017 Dell 15.6 Inch",
            "MacBook Pro");

    private static final Set<String> NON_PHONE_PRODUCTS = Set.of(
            "Sony vaio i5",
            "Sony vaio i7",
            "MacBook air",
            "Dell i7 8gb",
            "2017 Dell 15.6 Inch",
            "MacBook Pro",
            "Apple monitor 24",
            "ASUS Full HD");

    @Test(description = "Click the Phones category and verify phone products are listed")
    public void verifyPhonesCategoryShowsPhoneProducts() {
        List<String> phoneProducts = homePage.clickCategory("Phones").getVisibleProductNames();

        Assert.assertFalse(phoneProducts.isEmpty(), "No phone products were displayed.");
        Assert.assertTrue(phoneProducts.stream().allMatch(PHONE_PRODUCTS::contains),
                "Non-phone products were shown in the Phones category: " + phoneProducts);
    }

    @Test(description = "Click the Laptops category and verify laptop products are listed")
    public void verifyLaptopsCategoryShowsLaptopProducts() {
        List<String> laptopProducts = homePage.clickCategory("Laptops").getVisibleProductNames();

        Assert.assertFalse(laptopProducts.isEmpty(), "No laptop products were displayed.");
        Assert.assertTrue(laptopProducts.stream().allMatch(LAPTOP_PRODUCTS::contains),
                "Non-laptop products were shown in the Laptops category: " + laptopProducts);
    }

    @Test(description = "Click on a product and verify the product name, price, and description are shown")
    public void verifyProductDetailsAreDisplayed() {
        ProductDetailPage productDetailPage = homePage.openProduct("Samsung galaxy s6");

        Assert.assertEquals(productDetailPage.getProductName(), "Samsung galaxy s6");
        Assert.assertTrue(productDetailPage.getProductPriceValue() > 0, "Product price was not displayed correctly.");
        Assert.assertFalse(productDetailPage.getProductDescription().isEmpty(),
                "Product description should not be empty.");
    }

    @Test(description = "Verify clicking the Home link reloads the full product listing")
    public void verifyHomeLinkReloadsFullProductListing() {
        homePage.clickCategory("Phones");
        List<String> phonesOnlyListing = homePage.getVisibleProductNames();

        List<String> homeListing = homePage.clickHomeLink().getVisibleProductNames();

        Assert.assertFalse(homeListing.isEmpty(), "Home listing did not load any products.");
        Assert.assertTrue(phonesOnlyListing.stream().allMatch(PHONE_PRODUCTS::contains),
                "Phones category did not filter correctly before returning home.");
        Assert.assertTrue(homeListing.stream().anyMatch(NON_PHONE_PRODUCTS::contains),
                "Home listing did not reload products from outside the phone category: " + homeListing);
    }
}
