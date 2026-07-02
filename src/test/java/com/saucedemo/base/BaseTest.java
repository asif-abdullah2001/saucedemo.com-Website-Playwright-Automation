package com.saucedemo.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.saucedemo.config.TestConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.extension.ExtendWith;

import java.io.File;

@ExtendWith(TestResultWatcher.class)
public abstract class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    protected static ExtentReports extent;
    public static ExtentTest testLog;
    private static String currentClassName = "";

    @BeforeEach
    void setUp(TestInfo testInfo) {
        String className = testInfo.getTestClass().map(Class::getSimpleName).orElse("DefaultTest");
        String methodName = testInfo.getTestMethod().map(java.lang.reflect.Method::getName).orElse("test");

        if (!className.equals(currentClassName)) {
            currentClassName = className;
            extent = new ExtentReports();
            String reportPath = "reports/" + className + "/index.html";
            new File("reports/" + className).mkdirs();
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            extent.attachReporter(spark);
        }

        testLog = extent.createTest(methodName);

        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(TestConfig.isHeadless())
                .setSlowMo(TestConfig.getSlowMo()));
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1280, 720));
        page = context.newPage();
        page.setDefaultTimeout(TestConfig.getTimeoutMs());
    }

    @AfterEach
    void tearDown() {
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
