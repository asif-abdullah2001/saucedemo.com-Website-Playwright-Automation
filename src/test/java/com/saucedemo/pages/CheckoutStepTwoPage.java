package com.saucedemo.pages;

import com.microsoft.playwright.Page;

// Page Object representing the second step of checkout (overview and confirmation details)
public class CheckoutStepTwoPage {

    private final Page page;

    // Element selectors
    private static final String FINISH_BUTTON = "[data-test='finish']";

    public CheckoutStepTwoPage(Page page) {
        this.page = page;
    }

    // Click finish to complete the purchase/checkout
    public CheckoutCompletePage clickFinish() {
        page.locator(FINISH_BUTTON).click();
        return new CheckoutCompletePage(page);
    }

    // Check if the logo is visible
    public boolean isLogoVisible() {
        return page.getByText("Swag Labs").isVisible();
    }

    // Check if the page title is visible
    public boolean isTitleVisible() {
        return page.locator("[data-test='title']").isVisible();
    }

    // Check if a specific product title link is visible in the list
    public boolean isItemTitleLinkVisible(String itemId) {
        return page.locator("[data-test='item-" + itemId + "-title-link']").isVisible();
    }

    // Check if payment info label is visible
    public boolean isPaymentInfoLabelVisible() {
        return page.locator("[data-test='payment-info-label']").isVisible();
    }

    // Check if payment info value is visible
    public boolean isPaymentInfoValueVisible() {
        return page.locator("[data-test='payment-info-value']").isVisible();
    }

    // Check if shipping info label is visible
    public boolean isShippingInfoLabelVisible() {
        return page.locator("[data-test='shipping-info-label']").isVisible();
    }

    // Check if shipping info value is visible
    public boolean isShippingInfoValueVisible() {
        return page.locator("[data-test='shipping-info-value']").isVisible();
    }

    // Check if tax label is visible
    public boolean isTaxLabelVisible() {
        return page.locator("[data-test='tax-label']").isVisible();
    }
}
