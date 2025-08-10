package com.waracle.utils;

/**
 * Test Data Provider implementing Data Provider Pattern
 * Manages test data for different user scenarios
 */
public class TestDataProvider {

    // User credentials
    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PROBLEM_USER = "problem_user";
    public static final String PERFORMANCE_GLITCH_USER = "performance_glitch_user";
    public static final String PASSWORD = "secret_sauce";

    // Product names
    public static final String SAUCE_LABS_BACKPACK = "Sauce Labs Backpack";
    public static final String SAUCE_LABS_BIKE_LIGHT = "Sauce Labs Bike Light";
    public static final String SAUCE_LABS_BOLT_TSHIRT = "Sauce Labs Bolt T-Shirt";
    public static final String SAUCE_LABS_FLEECE_JACKET = "Sauce Labs Fleece Jacket";
    public static final String SAUCE_LABS_ONESIE = "Sauce Labs Onesie";
    public static final String TEST_ALLTHETHINGS_TSHIRT = "Test.allTheThings() T-Shirt (Red)";

    // Checkout information
    public static final String FIRST_NAME = "John";
    public static final String LAST_NAME = "Doe";
    public static final String POSTAL_CODE = "12345";

    // Error messages
    public static final String LOCKED_OUT_ERROR = "Sorry, this user has been locked out";
    public static final String USERNAME_REQUIRED_ERROR = "Username is required";
    public static final String PASSWORD_REQUIRED_ERROR = "Password is required";
    public static final String FIRST_NAME_REQUIRED_ERROR = "First Name is required";
    public static final String LAST_NAME_REQUIRED_ERROR = "Last Name is required";
    public static final String POSTAL_CODE_REQUIRED_ERROR = "Postal Code is required";

    // Success messages
    public static final String ORDER_CONFIRMATION = "Thank you for your order!";
    public static final String ORDER_DISPATCHED = "Your order has been dispatched";

    private TestDataProvider() {
        // Utility class - prevent instantiation
    }
}
