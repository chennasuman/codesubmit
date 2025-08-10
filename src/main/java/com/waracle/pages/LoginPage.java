package com.waracle.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Login Page Object implementing Page Object Model pattern
 */
public class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(className = "login_logo")
    private WebElement loginLogo;

    public void enterUsername(String username) {
        sendKeys(usernameField, username);
        logger.info("Entered username: {}", username);
    }

    public void enterPassword(String password) {
        sendKeys(passwordField, password);
        logger.info("Entered password");
    }

    public void clickLoginButton() {
        clickElement(loginButton);
        logger.info("Clicked login button");
    }

    public ProductsPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();

        // Return ProductsPage if login is successful
        if (getCurrentUrl().contains("inventory")) {
            logger.info("Login successful for user: {}", username);
            return new ProductsPage();
        }

        logger.warn("Login failed for user: {}", username);
        return null;
    }

    public String getErrorMessage() {
        if (isElementDisplayed(errorMessage)) {
            String error = getText(errorMessage);
            logger.info("Error message displayed: {}", error);
            return error;
        }
        return "";
    }

    public boolean isLoginPageDisplayed() {
        return isElementDisplayed(loginLogo) && isElementDisplayed(usernameField);
    }

    public boolean isErrorDisplayed() {
        return isElementDisplayed(errorMessage);
    }
}
