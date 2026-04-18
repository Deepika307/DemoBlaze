package com.srm.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.srm.demoblaze.base.BaseTest;
import com.srm.demoblaze.model.OrderDetails;
import com.srm.demoblaze.model.UserCredentials;
import com.srm.demoblaze.pages.CartPage;
import com.srm.demoblaze.pages.OrderModalPage;
import com.srm.demoblaze.testdata.TestDataFactory;

public class OrderTests extends BaseTest {

    @Test(description = "Place an order using Excel order details and verify the thank-you confirmation message and order ID")
    public void verifyOrderPlacementShowsConfirmationAndOrderId() {
        registerAndLoginNewUser();
        OrderDetails orderDetails = TestDataFactory.getPrimaryExcelOrderDetails();
        ensureCartIsEmpty();
        addProductToCartAndReturnPrice("Samsung galaxy s6");

        CartPage cartPage = homePage.goToCart();
        OrderModalPage orderModalPage = cartPage.openPlaceOrderModal();
        orderModalPage.fillOrderDetails(orderDetails).submitOrder();

        Assert.assertEquals(orderModalPage.getConfirmationTitle(), "Thank you for your purchase!");
        Assert.assertTrue(orderModalPage.getConfirmationText().contains("Id:"),
                "Order confirmation did not contain an order ID.");
        Assert.assertFalse(orderModalPage.extractOrderId().isEmpty(),
                "Order ID could not be extracted from the confirmation message.");

        orderModalPage.confirmPurchase();
    }

    @Test(description = "Attempt to place an order with empty name and credit card fields and verify the current application behavior")
    public void verifyOrderBehaviorWithEmptyNameAndCreditCardFields() {
        registerAndLoginNewUser();
        ensureCartIsEmpty();
        addProductToCartAndReturnPrice("Nokia lumia 1520");

        CartPage cartPage = homePage.goToCart();
        OrderModalPage orderModalPage = cartPage.openPlaceOrderModal();
        String alertText = orderModalPage.fillOrderDetails(TestDataFactory.createOrderDetailsWithEmptyNameAndCard())
                .submitOrderExpectingAlert();

        Assert.assertTrue(alertText.contains("Please fill out Name and Creditcard"),
                "Unexpected alert message for empty order fields: " + alertText);
    }
}
