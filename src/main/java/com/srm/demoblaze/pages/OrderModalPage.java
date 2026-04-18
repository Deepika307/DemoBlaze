package com.srm.demoblaze.pages;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.srm.demoblaze.model.OrderDetails;

public class OrderModalPage extends BasePage {

    private static final Pattern ORDER_ID_PATTERN = Pattern.compile("Id:\\s*(\\d+)");

    private final By modal = By.id("orderModal");
    private final By nameField = By.id("name");
    private final By countryField = By.id("country");
    private final By cityField = By.id("city");
    private final By creditCardField = By.id("card");
    private final By monthField = By.id("month");
    private final By yearField = By.id("year");
    private final By purchaseButton = By.xpath("//div[@id='orderModal']//button[normalize-space()='Purchase']");
    private final By confirmationTitle = By.cssSelector(".sweet-alert.showSweetAlert.visible h2");
    private final By confirmationMessage = By.cssSelector(".sweet-alert.showSweetAlert.visible p");
    private final By confirmationButton = By.cssSelector(".sweet-alert.showSweetAlert.visible .confirm");

    public OrderModalPage(WebDriver driver) {
        super(driver);
        waitForModalToAppear(modal);
    }

    public OrderModalPage fillOrderDetails(OrderDetails orderDetails) {
        type(nameField, orderDetails.getName());
        type(countryField, orderDetails.getCountry());
        type(cityField, orderDetails.getCity());
        type(creditCardField, orderDetails.getCreditCard());
        type(monthField, orderDetails.getMonth());
        type(yearField, orderDetails.getYear());
        return this;
    }

    public OrderModalPage submitOrder() {
        click(purchaseButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationTitle));
        return this;
    }

    public String submitOrderExpectingAlert() {
        click(purchaseButton);
        return waitForAlertAndAccept();
    }

    public String getConfirmationTitle() {
        return getText(confirmationTitle);
    }

    public String getConfirmationText() {
        return getText(confirmationMessage);
    }

    public String extractOrderId() {
        Matcher matcher = ORDER_ID_PATTERN.matcher(getConfirmationText());
        return matcher.find() ? matcher.group(1) : "";
    }

    public void confirmPurchase() {
        click(confirmationButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(confirmationButton));
    }
}
