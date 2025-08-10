package com.waracle.hooks;

import com.waracle.config.ConfigManager;
import com.waracle.config.WebDriverFactory;
import com.waracle.context.TestContext;
import com.waracle.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

/**
 * Test Hooks for managing test execution lifecycle
 * Handles WebDriver lifecycle, screenshot capture on test failures and other common operations
 */
public class TestHooks {

    private static final Logger logger = LoggerFactory.getLogger(TestHooks.class);
    private final ConfigManager config = ConfigManager.getInstance();

    @Before
    public void setUp() {
        // Reset test context before each scenario
        TestContext.reset();

        // Initialize WebDriver for each scenario
        try {
            WebDriverFactory.createDriver(WebDriverFactory.BrowserType.valueOf(
                config.getBrowser().toUpperCase()));
            logger.info("WebDriver initialized for scenario");

            // Handle any password change popup that might appear
            handlePasswordChangePopup();
        } catch (Exception e) {
            logger.error("Failed to initialize WebDriver: {}", e.getMessage());
            throw new RuntimeException("WebDriver initialization failed", e);
        }
    }

    /**
     * Handles password change popup by clicking OK/Accept button
     */
    private void handlePasswordChangePopup() {
        try {
            WebDriver driver = WebDriverFactory.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            // Wait for alert and accept it if present
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();
            logger.info("Password change popup detected with text: {}", alertText);
            alert.accept();
            logger.info("Password change popup dismissed successfully");
        } catch (Exception e) {
            // No alert present or timeout - this is normal
            logger.debug("No password change popup detected");
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                logger.error("Test scenario failed: {}", scenario.getName());

                // Capture screenshot only if WebDriver is still active
                try {
                    if (WebDriverFactory.getDriver() != null) {
                        String screenshotPath = ScreenshotUtils.captureFailureScreenshot(scenario.getName());

                        if (screenshotPath != null) {
                            // Attach screenshot to Cucumber report
                            byte[] screenshot = ((org.openqa.selenium.TakesScreenshot)
                                WebDriverFactory.getDriver())
                                .getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
                            scenario.attach(screenshot, "image/png", "Screenshot");
                        }
                    }
                } catch (Exception e) {
                    logger.warn("Failed to capture screenshot: {}", e.getMessage());
                }
            } else {
                logger.info("Test scenario passed: {}", scenario.getName());
            }
        } finally {
            // Always clean up WebDriver and test context after scenario
            try {
                WebDriverFactory.quitDriver();
                logger.info("WebDriver closed after scenario");
            } catch (Exception e) {
                logger.warn("Error while closing WebDriver: {}", e.getMessage());
            }
            TestContext.reset();
        }
    }
}
