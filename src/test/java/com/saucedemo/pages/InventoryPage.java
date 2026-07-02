package com.saucedemo.pages;

import com.microsoft.playwright.Page;

// Page Object representing the main product inventory screen
public class InventoryPage {

    private final Page page;

    // Element selectors
    private static final String CART_LINK = ".shopping_cart_link";

    public InventoryPage(Page page) {
        this.page = page;
    }

    // Add a specific product to the shopping cart by its locator test ID
    public InventoryPage addProductToCart(String productTestId) {
        page.locator("[data-test='add-to-cart-" + productTestId + "']").click();
        return this;
    }

    // Open the shopping cart page
    public CartPage openCart() {
        page.locator(CART_LINK).click();
        return new CartPage(page);
    }

    // Check if the logo is visible
    public boolean isLogoVisible() {
        return page.getByText("Swag Labs").isVisible();
    }

    // Check if the page title is visible
    public boolean isTitleVisible() {
        return page.locator("[data-test='title']").isVisible();
    }

    // Check if the navigation menu button is visible
    public boolean isMenuButtonVisible() {
        return page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON, 
                new Page.GetByRoleOptions().setName("Open Menu")).isVisible();
    }

    // Check if a specific product title link is visible
    public boolean isItemTitleLinkVisible(String itemId) {
        return page.locator("[data-test='item-" + itemId + "-title-link']").isVisible();
    }
}
