# Cursor Prompt — Sauce Demo Playwright Automation (Ideal Project)

Copy the prompt below and paste it into Cursor to generate or extend this project.

---

## Prompt (English)

```
Create an ideal, production-quality Playwright test automation project for https://www.saucedemo.com using Java, Maven, and the Page Object Model (POM) pattern.

Requirements:
1. Framework: Playwright (Java) + Maven + JUnit 5
2. Pattern: Page Object Model — separate page classes from test logic
3. Package: com.saucedemo

Project structure:
- src/test/java/com/saucedemo/base/BaseTest.java — browser setup/teardown
- src/test/java/com/saucedemo/config/TestConfig.java — load config.properties
- src/test/java/com/saucedemo/pages/ — one class per page:
  LoginPage, InventoryPage, CartPage, CheckoutStepOnePage, CheckoutStepTwoPage, CheckoutCompletePage
- src/test/java/com/saucedemo/tests/ — test classes only, no locators here
- src/test/resources/config.properties — base URL, credentials, headless, timeout

Automate these flows:
POSITIVE TEST:
- Login with standard_user / secret_sauce
- Add "Sauce Labs Backpack" to cart
- Open cart and proceed to checkout
- Fill first name, last name, postal code
- Finish order
- Assert: "Thank you for your order!" confirmation message

NEGATIVE TESTS (at least one):
- Submit checkout step one with empty fields → assert "Error: First Name is required"
- OR verify empty cart has 0 items

Best practices to follow:
- Use data-test selectors (e.g. [data-test='login-button'])
- Fluent page methods that return the next page object
- Externalize all config (no hardcoded URLs/credentials in tests)
- @BeforeEach/@AfterEach for isolated browser sessions
- @DisplayName on every test for readable reports
- assertAll for multiple assertions on confirmation page
- pom.xml with playwright, junit-jupiter, slf4j-simple
- exec-maven-plugin to install chromium on mvn validate
- README with setup and run instructions

Do NOT over-engineer: no unnecessary abstractions, factories, or reporting layers unless requested.
Keep the project minimal, clean, and interview-ready.
```

---

## Prompt (Bengali + English — Cursor e paste korar jonno)

```
Sauce Demo (https://www.saucedemo.com) er jonno ekta ideal Playwright automation project banao.

Tech stack:
- Playwright (Java)
- Maven
- JUnit 5
- Page Object Model (POM)

Project structure:
src/test/java/com/saucedemo/
  base/BaseTest.java          → browser open/close
  config/TestConfig.java      → config.properties theke data load
  pages/                      → protita page er alada class
    LoginPage, InventoryPage, CartPage,
    CheckoutStepOnePage, CheckoutStepTwoPage, CheckoutCompletePage
  tests/
    CheckoutFlowTest.java     → positive E2E flow
    CheckoutNegativeTest.java → negative test

src/test/resources/config.properties → URL, username, password, headless, timeout

Positive test flow:
1. Login (standard_user / secret_sauce)
2. Product cart e add koro (Sauce Labs Backpack)
3. Cart open kore checkout e jao
4. First name, last name, postal code fill koro
5. Order finish koro
6. Verify: "Thank you for your order!" message dekha jay

Negative test (ekta):
- Checkout form khali rekhe continue dile error message ashe
- Ba empty cart e kono item nei

Rules:
- Locator shudhu page class e, test class e na
- data-test attribute use koro stable selector er jonno
- Fluent API — method call chain kore readable flow
- Config hardcode koro na
- pom.xml e playwright + junit dependency thakbe
- README te setup o run command likho
- Over-engineering koro na — clean, minimal, professional project hobe
```

---

## Quick Commands Reference

```bash
mvn validate    # Install Playwright Chromium browser
mvn test        # Run all tests
mvn test -Dtest=CheckoutFlowTest   # Run single test class
```

Set `headless=false` in `config.properties` to watch the browser during debugging.
