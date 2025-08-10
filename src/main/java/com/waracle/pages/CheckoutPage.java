package com.waracle.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Checkout Page Object for checkout process
 */
public class CheckoutPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(className = "summary_subtotal_label")
    private WebElement subtotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> checkoutItemNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> checkoutItemPrices;

    public boolean isCheckoutStepOneDisplayed() {
        return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Checkout: Your Information");
    }

    public boolean isCheckoutStepTwoDisplayed() {
        return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Checkout: Overview");
    }

    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        sendKeys(firstNameField, firstName);
        sendKeys(lastNameField, lastName);
        sendKeys(postalCodeField, postalCode);
        logger.info("Filled checkout information: {} {} {}", firstName, lastName, postalCode);
    }

    public void clickContinue() {
        clickElement(continueButton);
        logger.info("Clicked continue button");
    }

    public void clickCancel() {
        clickElement(cancelButton);
        logger.info("Clicked cancel button");
    }

    public CheckoutCompletePage finishCheckout() {
        clickElement(finishButton);
        logger.info("Clicked finish button");
        return new CheckoutCompletePage();
    }

    public String getErrorMessage() {
        if (isElementDisplayed(errorMessage)) {
            return getText(errorMessage);
        }
        return "";
    }

    public String getSubtotal() {
        return getText(subtotalLabel);
    }

    public String getTax() {
        return getText(taxLabel);
    }

    public String getTotal() {
        return getText(totalLabel);
    }

    public List<String> getCheckoutItemNames() {
        return checkoutItemNames.stream()
                .map(this::getText)
                .toList();
    }
}
