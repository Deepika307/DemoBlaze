package com.srm.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpModalPage extends BasePage {

    private final By modal = By.id("signInModal");
    private final By usernameField = By.id("sign-username");
    private final By passwordField = By.id("sign-password");
    private final By signUpButton = By.xpath("//div[@id='signInModal']//button[normalize-space()='Sign up']");
    private final By closeButton = By.xpath("//div[@id='signInModal']//button[normalize-space()='Close']");

    public SignUpModalPage(WebDriver driver) {
        super(driver);
        waitForModalToAppear(modal);
    }

    public SignUpModalPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }

    public SignUpModalPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    public String signUp(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        click(signUpButton);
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
