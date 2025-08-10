package com.waracle.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Cart Page Object for shopping cart functionality
 */
public class CartPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> itemNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> itemPrices;

    @FindBy(css = ".cart_button")
    private List<WebElement> removeButtons;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(className = "cart_quantity")
    private List<WebElement> itemQuantities;

    public boolean isCartPageDisplayed() {
        try {
            // Wait for page to load
            Thread.sleep(1500);

            // Check multiple indicators for cart page
            String currentUrl = driver.getCurrentUrl();
            logger.info("Current URL: {}", currentUrl);

            // Primary check: URL contains cart
            if (currentUrl != null && currentUrl.contains("cart")) {
                logger.info("Cart page detected via URL");
                return true;
            }

            // Secondary check: page title
            try {
                if (isElementDisplayed(pageTitle)) {
                    String title = getText(pageTitle);
                    logger.info("Page title: {}", title);
                    if (title != null && title.equals("Your Cart")) {
                        logger.info("Cart page detected via title");
                        return true;
                    }
                }
            } catch (Exception e) {
                logger.debug("Could not check page title: {}", e.getMessage());
            }

            // Tertiary check: checkout button presence
            try {
                if (isElementDisplayed(checkoutButton)) {
                    logger.info("Cart page detected via checkout button");
                    return true;
                }
            } catch (Exception e) {
                logger.debug("Could not check checkout button: {}", e.getMessage());
            }

            logger.warn("Cart page not detected - URL: {}", currentUrl);
            return false;

        } catch (Exception e) {
            logger.error("Error checking if cart page is displayed: {}", e.getMessage());
            return false;
        }
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public void removeItemFromCart(String itemName) {
        for (int i = 0; i < itemNames.size(); i++) {
            if (getText(itemNames.get(i)).equals(itemName)) {
                clickElement(removeButtons.get(i));
                logger.info("Removed item from cart: {}", itemName);
                return;
            }
        }
        throw new RuntimeException("Item not found in cart: " + itemName);
    }

    public void continueShopping() {
        clickElement(continueShoppingButton);
        logger.info("Continued shopping");
    }

    public CheckoutPage proceedToCheckout() {
        clickElement(checkoutButton);
        logger.info("Proceeded to checkout");
        return new CheckoutPage();
    }

    public List<String> getCartItemNames() {
        return itemNames.stream()
                .map(this::getText)
                .toList();
    }

    public boolean isItemInCart(String itemName) {
        return getCartItemNames().contains(itemName);
    }

    public String getItemPrice(String itemName) {
        for (int i = 0; i < itemNames.size(); i++) {
            if (getText(itemNames.get(i)).equals(itemName)) {
                return getText(itemPrices.get(i));
            }
        }
        return "";
    }
}
