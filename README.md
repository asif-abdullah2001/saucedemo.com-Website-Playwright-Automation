# Sauce Demo — Playwright Automation

End-to-end test automation for [saucedemo.com](https://www.saucedemo.com) using **Playwright (Java)**, **Maven**, and the **Page Object Model (POM)** pattern.

---

## Prerequisites

- **Java Development Kit (JDK):** Version 17 or higher.
- **Maven:** A built-in Maven binary is bundled under `maven/apache-maven-3.9.9/bin/` if not globally installed.

---

## Local Setup & Troubleshooting Note

> [!IMPORTANT]
> The `exec-maven-plugin` configured in `pom.xml` (which installs the Playwright Chromium browser binaries) executes `com.microsoft.playwright.CLI`. Since this CLI calls `System.exit(0)` internally, it will exit and terminate the Maven JVM early.
> 
> To prevent this from blocking compilation and test runs, you **must** bypass the validate plugin execution by passing the `-Dexec.skip=true` property during Maven commands.

---

## Step-by-Step Local Execution

Open a terminal (such as PowerShell or CMD on Windows) in the project root directory.

### 1. Compile the Project
To compile the test classes and copy resource files to the target build folder, run:
```powershell
# Using the bundled Maven binary (Windows PowerShell):
.\maven\apache-maven-3.9.9\bin\mvn.cmd test-compile "-Dexec.skip=true"

# Or if you have global Maven installed:
mvn test-compile "-Dexec.skip=true"
```

### 2. Run Test Suites
You can run individual test classes or the entire test suite.

#### Run AddToCartTest (Positive Checkout Flow):
```powershell
# Bundled Maven (Windows):
.\maven\apache-maven-3.9.9\bin\mvn.cmd test "-Dtest=AddToCartTest" "-Dexec.skip=true"

# Global Maven:
mvn test "-Dtest=AddToCartTest" "-Dexec.skip=true"
```

#### Run LoginNegativeTest (Negative Validation Flow):
```powershell
# Bundled Maven (Windows):
.\maven\apache-maven-3.9.9\bin\mvn.cmd test "-Dtest=LoginNegativeTest" "-Dexec.skip=true"

# Global Maven:
mvn test "-Dtest=LoginNegativeTest" "-Dexec.skip=true"
```

#### Run All Tests in the Project:
```powershell
# Bundled Maven (Windows):
.\maven\apache-maven-3.9.9\bin\mvn.cmd test "-Dexec.skip=true"

# Global Maven:
mvn test "-Dexec.skip=true"
```

---

## Viewing Execution Reports

When tests finish running, Extent Spark Reports are automatically generated as static HTML pages in the `reports/` folder. Both reports are kept and will not overwrite each other.

- **AddToCartTest Report:** [reports/AddToCartTest/index.html](file:///c:/Users/user/Downloads/Sauce%20Demo/reports/AddToCartTest/index.html)
- **LoginNegativeTest Report:** [reports/LoginNegativeTest/index.html](file:///c:/Users/user/Downloads/Sauce%20Demo/reports/LoginNegativeTest/index.html)

Open these files in any web browser to view step-by-step logs, durations, and status assertions.

---

## Project Structure

```
src/test/java/com/saucedemo/
├── base/           # Browser setup, teardown and ExtentReports lifecycle (BaseTest, TestResultWatcher)
├── config/         # Classpath properties file loader (TestConfig)
├── pages/          # Page Object classes (LoginPage, InventoryPage, CartPage, Checkout pages)
└── tests/          # JUnit 5 test cases (AddToCartTest, LoginNegativeTest)
src/test/resources/
└── config.properties
```

---

## External Configuration

Edit the [config.properties](file:///c:/Users/user/Downloads/Sauce%20Demo/src/test/resources/config.properties) file to adjust the run profile:

| Property | Default | Description |
| :--- | :--- | :--- |
| `base.url` | `https://www.saucedemo.com` | Base URL of Sauce Demo application |
| `standard.username` | `standard_user` | Username for positive checkout scenario |
| `standard.password` | `secret_sauce` | Password for standard login |
| `headless` | `false` | Set to `true` to run browser tests headlessly in background |
| `slow.mo` | `0` | Delay (ms) between UI steps for debugging visibility |
| `timeout.ms` | `10000` | Default Playwright page/element locator timeout |
