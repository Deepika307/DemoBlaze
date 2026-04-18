package com.srm.demoblaze.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.srm.demoblaze.config.ConfigReader;

public class HomePage extends BasePage {

    private final By loginLink = By.id("login2");
    private final By signUpLink = By.id("signin2");
    private final By logoutLink = By.id("logout2");
    private final By cartLink = By.id("cartur");
    private final By homeLink = By.cssSelector("a.nav-link[href='index.html']");
    private final By welcomeUserLabel = By.id("nameofuser");
    private final By productCards = By.cssSelector("#tbodyid .card");
    private final By productLinks = By.cssSelector("#tbodyid .card-title a");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(ConfigReader.getBaseUrl());
        return waitForProductsToLoad();
    }

    public HomePage waitForProductsToLoad() {
        waitForElementCountToBeMoreThan(productLinks, 0);
        shortStabilityWait(productLinks);
        return this;
    }

    public SignUpModalPage openSignUpModal() {
        click(signUpLink);
        return new SignUpModalPage(driver);
    }

    public LoginModalPage openLoginModal() {
        click(loginLink);
        return new LoginModalPage(driver);
    }

    public HomePage clickCategory(String categoryName) {
        List<WebElement> cardsBeforeClick = driver.findElements(productCards);
        WebElement firstCard = cardsBeforeClick.isEmpty() ? null : cardsBeforeClick.get(0);
        click(By.linkText(categoryName));
        if (firstCard != null) {
            wait.until(ExpectedConditions.stalenessOf(firstCard));
        }
        return waitForProductsToLoad();
    }

    public HomePage clickHomeLink() {
        click(homeLink);
        return waitForProductsToLoad();
    }

    public List<String> getVisibleProductNames() {
        waitForProductsToLoad();
        return getTexts(productLinks);
    }

    public ProductDetailPage openProduct(String productName) {
        click(By.xpath("//a[normalize-space()='" + productName + "']"));
        return new ProductDetailPage(driver);
    }

    public CartPage goToCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public void waitForWelcomeUser(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeUserLabel));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(welcomeUserLabel, username));
    }

    public String getWelcomeUsernameText() {
        return getText(welcomeUserLabel);
    }

    public boolean isWelcomeUserVisible() {
        return isDisplayed(welcomeUserLabel);
    }

    public void clickLogout() {
        click(logoutLink);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(welcomeUserLabel));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginLink));
    }
}
