package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AddToCartTest extends BaseTest {

    @Test
    @DisplayName("Should add product to cart and complete checkout with detailed assertions")
    void shouldAddToCartAndCompleteCheckout() {
        LoginPage loginPage = new LoginPage(page).open();
        testLog.info("Navigated to Sauce Demo LoginPage");
        assertTrue(loginPage.isLogoVisible(), "Swag Labs logo should be visible on login page");
        testLog.pass("Verified Swag Labs logo on login page");

        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        testLog.info("Logged in as standard_user");
        
        assertAll("Inventory Page assertions",
                () -> assertTrue(inventoryPage.isLogoVisible(), "Logo should be visible on inventory page"),
                () -> assertTrue(inventoryPage.isTitleVisible(), "Title should be visible on inventory page"),
                () -> assertTrue(inventoryPage.isMenuButtonVisible(), "Menu button should be visible on inventory page"),
                () -> assertTrue(inventoryPage.isItemTitleLinkVisible("4"), "Item-4 title link should be visible on inventory page")
        );
        testLog.pass("Verified Inventory Page elements (Logo, Title, Menu button, Item link)");

        inventoryPage.addProductToCart("sauce-labs-backpack");
        testLog.info("Added Sauce Labs Backpack to the cart");
        
        CartPage cartPage = inventoryPage.openCart();
        testLog.info("Opened the Shopping Cart page");
        assertTrue(cartPage.isDisplayed(), "Cart page should be visible");
        testLog.pass("Verified Cart Page visibility");

        CheckoutStepOnePage checkoutStepOnePage = cartPage.proceedToCheckout();
        testLog.info("Clicked checkout button to proceed to Checkout Step One");
        assertTrue(checkoutStepOnePage.isDisplayed(), "Checkout Step One page should be visible");

        // Use test data specified by user (asif, abdullah, 6000)
        CheckoutStepTwoPage checkoutStepTwoPage = checkoutStepOnePage
                .fillCheckoutInfo("asif", "abdullah", "6000")
                .clickContinue();
        testLog.info("Filled checkout info: First Name = asif, Last Name = abdullah, Postal Code = 6000, and clicked Continue");

        assertAll("Checkout Step Two assertions",
                () -> assertTrue(checkoutStepTwoPage.isLogoVisible(), "Logo should be visible on checkout step two page"),
                () -> assertTrue(checkoutStepTwoPage.isTitleVisible(), "Title should be visible on checkout step two page"),
                () -> assertTrue(checkoutStepTwoPage.isItemTitleLinkVisible("4"), "Item-4 title link should be visible on checkout step two page"),
                () -> assertTrue(checkoutStepTwoPage.isPaymentInfoLabelVisible(), "Payment info label should be visible"),
                () -> assertTrue(checkoutStepTwoPage.isPaymentInfoValueVisible(), "Payment info value should be visible"),
                () -> assertTrue(checkoutStepTwoPage.isShippingInfoLabelVisible(), "Shipping info label should be visible"),
                () -> assertTrue(checkoutStepTwoPage.isShippingInfoValueVisible(), "Shipping info value should be visible"),
                () -> assertTrue(checkoutStepTwoPage.isTaxLabelVisible(), "Tax label should be visible")
        );
        testLog.pass("Verified Checkout Step Two elements (Overview details, labels, and tax)");

        CheckoutCompletePage checkoutCompletePage = checkoutStepTwoPage.clickFinish();
        testLog.info("Clicked Finish button to complete order");

        assertAll("Checkout Complete assertions",
                () -> assertTrue(checkoutCompletePage.isPonyExpressVisible(), "Pony Express image should be visible"),
                () -> assertTrue(checkoutCompletePage.isCompleteHeaderVisible(), "Complete header should be visible"),
                () -> assertTrue(checkoutCompletePage.isCompleteTextVisible(), "Complete text should be visible")
        );
        testLog.pass("Verified Order Confirmation complete details (Thank you for your order!)");

        InventoryPage homePage = checkoutCompletePage.clickBackHome();
        testLog.info("Clicked Back Home button to return to Inventory Page");
        assertTrue(homePage.isLogoVisible(), "Swag Labs logo should be visible on inventory page after returning home");
        testLog.pass("Verified Inventory Page logo visibility after returning home");
    }
}
