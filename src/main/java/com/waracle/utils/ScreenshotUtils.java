package com.waracle.utils;

import com.waracle.config.WebDriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Screenshot Utility for capturing screenshots during test execution
 * Useful for debugging failed tests and generating evidence
 */
public class ScreenshotUtils {

    private static final Logger logger = LoggerFactory.getLogger(ScreenshotUtils.class);
    private static final String SCREENSHOT_DIR = "target/screenshots";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    static {
        createScreenshotDirectory();
    }

    private static void createScreenshotDirectory() {
        try {
            Path screenshotPath = Paths.get(SCREENSHOT_DIR);
            if (!Files.exists(screenshotPath)) {
                Files.createDirectories(screenshotPath);
                logger.info("Created screenshot directory: {}", SCREENSHOT_DIR);
            }
        } catch (IOException e) {
            logger.error("Failed to create screenshot directory", e);
        }
    }

    /**
     * Captures a screenshot with a custom filename
     */
    public static String captureScreenshot(String testName) {
        WebDriver driver = WebDriverFactory.getDriver();
        if (driver == null) {
            logger.warn("WebDriver is null, cannot capture screenshot");
            return null;
        }

        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

            String timestamp = LocalDateTime.now().format(DATE_FORMAT);
            String fileName = String.format("%s_%s.png", testName, timestamp);
            Path targetPath = Paths.get(SCREENSHOT_DIR, fileName);

            Files.copy(sourceFile.toPath(), targetPath);

            String absolutePath = targetPath.toAbsolutePath().toString();
            logger.info("Screenshot captured: {}", absolutePath);
            return absolutePath;

        } catch (IOException e) {
            logger.error("Failed to capture screenshot", e);
            return null;
        }
    }

    /**
     * Captures a screenshot for failed tests
     */
    public static String captureFailureScreenshot(String scenarioName) {
        return captureScreenshot("FAILED_" + scenarioName.replaceAll(" ", "_"));
    }
}
