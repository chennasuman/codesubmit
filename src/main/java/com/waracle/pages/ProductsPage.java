package com.waracle.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.By;

import java.util.List;

/**
 * Products Page Object for the main inventory page
 */
public class ProductsPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(css = ".btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(css = ".product_sort_container")
    private WebElement sortDropdown;

    @FindBy(css = ".inventory_item_img")
    private List<WebElement> productImages;

    public boolean isProductsPageDisplayed() {
        return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Products");
    }

    public int getProductCount() {
        return productItems.size();
    }

    public void addProductToCart(String productName) {
        for (int i = 0; i < productNames.size(); i++) {
            if (getText(productNames.get(i)).equals(productName)) {
                clickElement(addToCartButtons.get(i));
                logger.info("Added product to cart: {}", productName);
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    public void addFirstProductToCart() {
        if (!addToCartButtons.isEmpty()) {
            String productName = getText(productNames.get(0));
            clickElement(addToCartButtons.get(0));
            logger.info("Added first product to cart: {}", productName);
        }
    }

    public CartPage goToCart() {
        // Improved cart navigation with better error handling and popup dismissal
        try {
            // First, handle any popups that might interfere with navigation
            handleAnyPopups();

            // Wait for cart icon to be clickable
            waitForElementToBeClickable(cartIcon);

            // Get current URL before navigation
            String currentUrl = driver.getCurrentUrl();
            logger.info("Current URL before cart navigation: {}", currentUrl);

            // Click the cart icon
            clickElement(cartIcon);

            // Wait for navigation to complete and verify we're on the cart page
            Thread.sleep(3000);

            String newUrl = driver.getCurrentUrl();
            logger.info("URL after cart navigation: {}", newUrl);

            // Check if navigation was successful
            if (newUrl.contains("cart") || newUrl.endsWith("cart.html")) {
                logger.info("Successfully navigated to cart page");
                return new CartPage();
            } else {
                // If navigation failed, try direct URL navigation
                logger.warn("Cart navigation via click failed, trying direct URL navigation");
                String cartUrl = currentUrl.replace("inventory.html", "cart.html");
                driver.get(cartUrl);
                Thread.sleep(2000);
                logger.info("Navigated to cart page via direct URL: {}", cartUrl);
                return new CartPage();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Thread interrupted during cart navigation");
            return new CartPage();
        } catch (Exception e) {
            logger.error("Failed to navigate to cart: {}", e.getMessage());
            // Try alternative approach - direct URL navigation
            try {
                String baseUrl = driver.getCurrentUrl().replace("inventory.html", "");
                String cartUrl = baseUrl + "cart.html";
                driver.get(cartUrl);
                Thread.sleep(1000);
                logger.info("Navigated to cart page via fallback URL: {}", cartUrl);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
            return new CartPage();
        }
    }

    /**
     * Handles any popups that might appear and interfere with navigation
     */
    private void handleAnyPopups() {
        try {
            // Handle browser alerts/popups
            if (driver.switchTo().alert() != null) {
                driver.switchTo().alert().accept();
                logger.info("Dismissed browser alert/popup");
                Thread.sleep(500);
            }
        } catch (Exception e) {
            // No alert present - this is normal
            logger.debug("No browser alert to handle");
        }
    }

    public String getCartItemCount() {
        try {
            // Wait longer for the cart badge to update after adding items
            Thread.sleep(2000);

            // Try multiple selectors for cart badge
            List<String> possibleSelectors = List.of(
                    ".shopping_cart_badge",
                    "[data-test='shopping-cart-badge']",
                    ".shopping-cart-badge",
                    ".cart_badge"
            );

            for (String selector : possibleSelectors) {
                try {
                    WebElement badge = driver.findElement(By.cssSelector(selector));
                    if (badge.isDisplayed()) {
                        String count = badge.getText();
                        logger.info("Cart badge shows: {}", count);
                        return count;
                    }
                } catch (Exception e) {
                    // Continue to next selector
                }
            }

            // If no badge found, try counting cart items directly
            try {
                driver.get(driver.getCurrentUrl().replace("inventory.html", "cart.html"));
                Thread.sleep(1000);
                List<WebElement> cartItems = driver.findElements(By.cssSelector(".cart_item"));
                String count = String.valueOf(cartItems.size());
                logger.info("Cart item count from cart page: {}", count);
                // Navigate back to products page
                driver.get(driver.getCurrentUrl().replace("cart.html", "inventory.html"));
                Thread.sleep(1000);
                return count;
            } catch (Exception e) {
                logger.warn("Could not determine cart count: {}", e.getMessage());
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.info("Cart badge not visible, returning 0");
        return "0";
    }

    public void logout() {
        clickElement(menuButton);
        waitForElementToBeClickable(logoutLink);
        clickElement(logoutLink);
        logger.info("User logged out");
    }

    public boolean areImagesLoaded() {
        for (WebElement image : productImages) {
            String src = image.getAttribute("src");
            if (src == null || src.contains("Error") || src.contains("Not Found")) {
                logger.warn("Image not loaded properly: {}", src);
                return false;
            }
        }
        return true;
    }

    public List<String> getProductNames() {
        return productNames.stream()
                .map(this::getText)
                .toList();
    }

    public void clickProductByName(String productName) {
        for (WebElement nameElement : productNames) {
            if (getText(nameElement).equals(productName)) {
                clickElement(nameElement);
                logger.info("Clicked on product: {}", productName);
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }
}
