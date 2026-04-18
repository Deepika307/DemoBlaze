package com.srm.demoblaze.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private final By cartRows = By.cssSelector("#tbodyid tr");
    private final By productNameCells = By.cssSelector("#tbodyid tr td:nth-child(2)");
    private final By totalPriceLabel = By.id("totalp");
    private final By placeOrderButton = By.xpath("//button[normalize-space()='Place Order']");
    private final By homeLink = By.cssSelector("a.nav-link[href='index.html']");

    public CartPage(WebDriver driver) {
        super(driver);
        waitForElementVisible(placeOrderButton);
    }

    public List<String> getCartProductNames() {
        return getTexts(productNameCells);
    }

    public CartPage waitForProductToAppear(String productName) {
        wait.until(driver -> getCartProductNames().contains(productName));
        return this;
    }

    public CartPage waitForProductsCountAtLeast(int count) {
        wait.until(driver -> driver.findElements(productNameCells).size() >= count);
        return this;
    }

    public CartPage waitForProductToDisappear(String productName) {
        wait.until(driver -> !getCartProductNames().contains(productName));
        return this;
    }

    public CartPage waitForTotalToBe(int expectedTotal) {
        wait.until(driver -> !driver.findElements(totalPriceLabel).isEmpty()
                && String.valueOf(expectedTotal).equals(driver.findElement(totalPriceLabel).getText().trim()));
        return this;
    }

    public boolean isProductPresent(String productName) {
        return getCartProductNames().stream().anyMatch(name -> name.equals(productName));
    }

    public int getProductPrice(String productName) {
        By productPriceLocator = By.xpath("//tbody[@id='tbodyid']/tr[td[2][normalize-space()='" + productName
                + "']]/td[3]");
        return Integer.parseInt(getText(productPriceLocator));
    }

    public void deleteProduct(String productName) {
        int rowsBeforeDelete = driver.findElements(cartRows).size();
        By deleteLink = By.xpath("//tbody[@id='tbodyid']/tr[td[2][normalize-space()='" + productName
                + "']]//a[normalize-space()='Delete']");
        click(deleteLink);
        waitForElementCountToBeLessThan(cartRows, rowsBeforeDelete);
    }

    public int getDisplayedTotal() {
        if (!driver.findElements(cartRows).isEmpty()) {
            wait.until(driver -> !driver.findElements(totalPriceLabel).isEmpty()
                    && !driver.findElement(totalPriceLabel).getText().trim().isEmpty());
        }
        if (driver.findElements(totalPriceLabel).isEmpty()) {
            return 0;
        }
        String totalText = driver.findElement(totalPriceLabel).getText().trim();
        return totalText.isEmpty() ? 0 : Integer.parseInt(totalText);
    }

    public void clearCart() {
        while (!driver.findElements(cartRows).isEmpty()) {
            String firstProductName = getCartProductNames().get(0);
            deleteProduct(firstProductName);
        }
    }

    public OrderModalPage openPlaceOrderModal() {
        click(placeOrderButton);
        return new OrderModalPage(driver);
    }

    public HomePage goToHomePage() {
        click(homeLink);
        return new HomePage(driver).waitForProductsToLoad();
    }
}
