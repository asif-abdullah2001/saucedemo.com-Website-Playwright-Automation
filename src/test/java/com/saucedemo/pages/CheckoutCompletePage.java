package com.saucedemo.pages;

import com.microsoft.playwright.Page;

// Page Object representing the final checkout completion screen
public class CheckoutCompletePage {

    private final Page page;

    // Element selectors
    private static final String COMPLETE_HEADER = "[data-test='complete-header']";
    private static final String COMPLETE_TEXT = "[data-test='complete-text']";
    private static final String BACK_HOME_BUTTON = "[data-test='back-to-products']";

    public CheckoutCompletePage(Page page) {
        this.page = page;
    }

    // Click back home button to return to the product inventory page
    public InventoryPage clickBackHome() {
        page.locator(BACK_HOME_BUTTON).click();
        return new InventoryPage(page);
    }

    // Check if the Pony Express visual image is visible
    public boolean isPonyExpressVisible() {
        return page.locator("[data-test='pony-express']").isVisible();
    }

    // Check if the order completion header is visible
    public boolean isCompleteHeaderVisible() {
        return page.locator(COMPLETE_HEADER).isVisible();
    }

    // Check if the order completion subtext is visible
    public boolean isCompleteTextVisible() {
        return page.locator(COMPLETE_TEXT).isVisible();
    }
}
