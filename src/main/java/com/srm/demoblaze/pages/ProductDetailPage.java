package com.srm.demoblaze.pages;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage extends BasePage {

    private static final Pattern PRICE_PATTERN = Pattern.compile("(\\d+)");

    private final By productName = By.cssSelector(".name");
    private final By productPrice = By.cssSelector(".price-container");
    private final By productDescription = By.cssSelector("#more-information p");
    private final By addToCartButton = By.linkText("Add to cart");
    private final By homeLink = By.cssSelector("a.nav-link[href='index.html']");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
        waitForElementVisible(productName);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPriceText() {
        return getText(productPrice);
    }

    public int getProductPriceValue() {
        Matcher matcher = PRICE_PATTERN.matcher(getProductPriceText());
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        throw new IllegalStateException("Unable to parse product price from text: " + getProductPriceText());
    }

    public String getProductDescription() {
        return getText(productDescription);
    }

    public String addProductToCart() {
        click(addToCartButton);
        return waitForAlertAndAccept();
    }

    public HomePage goToHomePage() {
        click(homeLink);
        return new HomePage(driver).waitForProductsToLoad();
    }
}
