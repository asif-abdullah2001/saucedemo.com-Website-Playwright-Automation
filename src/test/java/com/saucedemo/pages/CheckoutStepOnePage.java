package com.saucedemo.pages;

import com.microsoft.playwright.Page;

// Page Object representing the first step of checkout (entering user information)
public class CheckoutStepOnePage {

    private final Page page;

    // Element selectors
    private static final String FIRST_NAME_INPUT = "[data-test='firstName']";
    private static final String LAST_NAME_INPUT = "[data-test='lastName']";
    private static final String POSTAL_CODE_INPUT = "[data-test='postalCode']";
    private static final String CONTINUE_BUTTON = "[data-test='continue']";

    public CheckoutStepOnePage(Page page) {
        this.page = page;
    }

    // Input first name
    public CheckoutStepOnePage enterFirstName(String firstName) {
        page.locator(FIRST_NAME_INPUT).fill(firstName);
        return this;
    }

    // Input last name
    public CheckoutStepOnePage enterLastName(String lastName) {
        page.locator(LAST_NAME_INPUT).fill(lastName);
        return this;
    }

    // Input postal code
    public CheckoutStepOnePage enterPostalCode(String postalCode) {
        page.locator(POSTAL_CODE_INPUT).fill(postalCode);
        return this;
    }

    // Fill all checkout info fields
    public CheckoutStepOnePage fillCheckoutInfo(String firstName, String lastName, String postalCode) {
        return enterFirstName(firstName)
                .enterLastName(lastName)
                .enterPostalCode(postalCode);
    }

    // Click continue to proceed to step two
    public CheckoutStepTwoPage clickContinue() {
        page.locator(CONTINUE_BUTTON).click();
        return new CheckoutStepTwoPage(page);
    }

    // Check if the page is visible (based on first name input field visibility)
    public boolean isDisplayed() {
        return page.locator(FIRST_NAME_INPUT).isVisible();
    }
}
