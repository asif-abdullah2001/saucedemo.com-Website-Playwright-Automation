package com.saucedemo.base;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

public class TestResultWatcher implements TestWatcher {
    @Override
    public void testSuccessful(ExtensionContext context) {
        if (BaseTest.testLog != null) {
            BaseTest.testLog.pass("Test passed successfully.");
        }
        flushExtent();
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        if (BaseTest.testLog != null) {
            BaseTest.testLog.fail(cause);
        }
        flushExtent();
    }

    private void flushExtent() {
        if (BaseTest.extent != null) {
            BaseTest.extent.flush();
        }
    }
}
