package com.waracle.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Checkout Complete Page Object for order confirmation
 */
public class CheckoutCompletePage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "complete-header")
    private WebElement confirmationHeader;

    @FindBy(className = "complete-text")
    private WebElement confirmationText;

    @FindBy(id = "back-to-products")
    private WebElement backHomeButton;

    @FindBy(className = "pony_express")
    private WebElement confirmationImage;

    public boolean isCheckoutCompletePageDisplayed() {
        return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Checkout: Complete!");
    }

    public String getConfirmationHeader() {
        return getText(confirmationHeader);
    }

    public String getConfirmationText() {
        return getText(confirmationText);
    }

    public ProductsPage goBackToProducts() {
        clickElement(backHomeButton);
        logger.info("Navigated back to products page");
        return new ProductsPage();
    }

    public boolean isOrderConfirmed() {
        return isElementDisplayed(confirmationHeader) &&
               getText(confirmationHeader).contains("Thank you for your order!");
    }
}
