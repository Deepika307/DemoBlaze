package com.srm.demoblaze.base;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.srm.demoblaze.driver.DriverFactory;
import com.srm.demoblaze.model.UserCredentials;
import com.srm.demoblaze.pages.CartPage;
import com.srm.demoblaze.pages.HomePage;
import com.srm.demoblaze.pages.LoginModalPage;
import com.srm.demoblaze.pages.ProductDetailPage;
import com.srm.demoblaze.pages.SignUpModalPage;
import com.srm.demoblaze.testdata.TestDataFactory;

public abstract class BaseTest {

    protected WebDriver driver;
    protected HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initializeDriver();
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver).open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected UserCredentials registerNewUser() {
        UserCredentials userCredentials = TestDataFactory.createUniqueSignupUserFromExcelSeed();
        SignUpModalPage signUpModalPage = homePage.openSignUpModal();
        String alertText = signUpModalPage.signUp(userCredentials.getUsername(), userCredentials.getPassword());
        Assert.assertTrue(alertText.contains("Sign up successful"),
                "Unexpected sign-up alert message: " + alertText);
        homePage = new HomePage(driver).open();
        return userCredentials;
    }

    protected void loginWith(UserCredentials userCredentials) {
        LoginModalPage loginModalPage = homePage.openLoginModal();
        loginModalPage.login(userCredentials.getUsername(), userCredentials.getPassword());
        homePage.waitForWelcomeUser(userCredentials.getUsername());
    }

    protected UserCredentials registerAndLoginNewUser() {
        UserCredentials userCredentials = registerNewUser();
        loginWith(userCredentials);
        return userCredentials;
    }

    protected int addProductToCartAndReturnPrice(String productName) {
        ProductDetailPage productDetailPage = homePage.openProduct(productName);
        int productPrice = productDetailPage.getProductPriceValue();
        String alertText = productDetailPage.addProductToCart();
        Assert.assertTrue(alertText.contains("Product added"),
                "Unexpected add-to-cart alert message: " + alertText);
        homePage = productDetailPage.goToHomePage();
        return productPrice;
    }

    protected CartPage clearCartAndOpenCartPage() {
        CartPage cartPage = homePage.goToCart();
        cartPage.clearCart();
        return cartPage;
    }

    protected void ensureCartIsEmpty() {
        CartPage cartPage = clearCartAndOpenCartPage();
        homePage = cartPage.goToHomePage();
    }
}
