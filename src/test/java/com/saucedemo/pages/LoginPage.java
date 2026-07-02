package com.saucedemo.pages;

import com.microsoft.playwright.Page;
import com.saucedemo.config.TestConfig;

// Page Object representing the Sauce Demo login screen
public class LoginPage {

    private final Page page;

    // Element selectors
    private static final String USERNAME_INPUT = "[data-test='username']";
    private static final String PASSWORD_INPUT = "[data-test='password']";
    private static final String LOGIN_BUTTON = "[data-test='login-button']";
    private static final String ERROR_MESSAGE = "[data-test='error']";

    public LoginPage(Page page) {
        this.page = page;
    }

    // Open the login page URL
    public LoginPage open() {
        page.navigate(TestConfig.getBaseUrl());
        return this;
    }

    // Input username in the login field
    public LoginPage enterUsername(String username) {
        page.locator(USERNAME_INPUT).fill(username);
        return this;
    }

    // Input password in the login field
    public LoginPage enterPassword(String password) {
        page.locator(PASSWORD_INPUT).fill(password);
        return this;
    }

    // Click login button to navigate to inventory
    public InventoryPage clickLogin() {
        page.locator(LOGIN_BUTTON).click();
        return new InventoryPage(page);
    }

    // Standard user login helper flow
    public InventoryPage loginAsStandardUser() {
        return open()
                .enterUsername(TestConfig.getStandardUsername())
                .enterPassword(TestConfig.getStandardPassword())
                .clickLogin();
    }

    // Retrieve error message text for negative tests
    public String getErrorMessage() {
        return page.locator(ERROR_MESSAGE).innerText();
    }

    // Check if the logo is visible on the page
    public boolean isLogoVisible() {
        return page.getByText("Swag Labs").isVisible();
    }
}
