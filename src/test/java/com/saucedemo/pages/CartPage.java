package com.saucedemo.pages;

import com.microsoft.playwright.Page;

// Page Object representing the shopping cart screen
public class CartPage {

    private final Page page;

    // Element selectors
    private static final String CART_LIST = ".cart_list";
    private static final String CHECKOUT_BUTTON = "[data-test='checkout']";

    public CartPage(Page page) {
        this.page = page;
    }

    // Proceed from cart to step one of checkout
    public CheckoutStepOnePage proceedToCheckout() {
        page.locator(CHECKOUT_BUTTON).click();
        return new CheckoutStepOnePage(page);
    }

    // Check if the cart list is visible/displayed
    public boolean isDisplayed() {
        return page.locator(CART_LIST).isVisible();
    }
}
