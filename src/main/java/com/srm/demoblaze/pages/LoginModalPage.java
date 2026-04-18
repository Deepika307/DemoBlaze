package com.srm.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginModalPage extends BasePage {

    private final By modal = By.id("logInModal");
    private final By usernameField = By.id("loginusername");
    private final By passwordField = By.id("loginpassword");
    private final By loginButton = By.xpath("//div[@id='logInModal']//button[normalize-space()='Log in']");
    private final By closeButton = By.xpath("//div[@id='logInModal']//button[normalize-space()='Close']");

    public LoginModalPage(WebDriver driver) {
        super(driver);
        waitForModalToAppear(modal);
    }

    public LoginModalPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }

    public LoginModalPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    public HomePage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        click(loginButton);
        waitForInvisibility(modal);
        return new HomePage(driver);
    }

    public String loginExpectingAlert(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        click(loginButton);
        return waitForAlertAndAccept();
    }

    public String getEnteredUsername() {
        return getValue(usernameField);
    }

    public String getEnteredPassword() {
        return getValue(passwordField);
    }

    public void closeModal() {
        click(closeButton);
        waitForInvisibility(modal);
    }
}
