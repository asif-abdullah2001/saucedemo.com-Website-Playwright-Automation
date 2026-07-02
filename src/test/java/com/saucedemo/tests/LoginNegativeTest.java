package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginNegativeTest extends BaseTest {

    @Test
    @DisplayName("Should show error when username is empty")
    void shouldShowErrorWhenUsernameIsEmpty() {
        LoginPage loginPage = new LoginPage(page).open();
        testLog.info("Navigated to Sauce Demo LoginPage");
        
        loginPage.enterUsername("")
                .enterPassword("secret_sauce")
                .clickLogin();
        testLog.info("Attempted login with empty username and valid password");
        
        String errorMessage = loginPage.getErrorMessage();
        testLog.info("Error message displayed: " + errorMessage);
        
        assertTrue(errorMessage.contains("Username is required"), "Error message should state Username is required");
        testLog.pass("Verified empty username negative flow");
    }

    @Test
    @DisplayName("Should show error when password is empty")
    void shouldShowErrorWhenPasswordIsEmpty() {
        LoginPage loginPage = new LoginPage(page).open();
        testLog.info("Navigated to Sauce Demo LoginPage");
        
        loginPage.enterUsername("standard_user")
                .enterPassword("")
                .clickLogin();
        testLog.info("Attempted login with valid username and empty password");
        
        String errorMessage = loginPage.getErrorMessage();
        testLog.info("Error message displayed: " + errorMessage);
        
        assertTrue(errorMessage.contains("Password is required"), "Error message should state Password is required");
        testLog.pass("Verified empty password negative flow");
    }

    @Test
    @DisplayName("Should show error when credentials are invalid")
    void shouldShowErrorWhenCredentialsAreInvalid() {
        LoginPage loginPage = new LoginPage(page).open();
        testLog.info("Navigated to Sauce Demo LoginPage");
        
        loginPage.enterUsername("invalid_user")
                .enterPassword("invalid_password")
                .clickLogin();
        testLog.info("Attempted login with invalid credentials");
        
        String errorMessage = loginPage.getErrorMessage();
        testLog.info("Error message displayed: " + errorMessage);
        
        assertTrue(errorMessage.contains("Username and password do not match any user in this service"), 
                "Error message should state credentials do not match");
        testLog.pass("Verified invalid credentials negative flow");
    }
}
