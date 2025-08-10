package com.waracle.context;

import com.waracle.pages.*;

/**
 * Shared test context to maintain page object instances across step definitions
 * This ensures consistent state management between different step definition classes
 */
public class TestContext {

    private static final ThreadLocal<TestContext> context = new ThreadLocal<>();

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private CheckoutCompletePage checkoutCompletePage;

    public static TestContext getInstance() {
        TestContext testContext = context.get();
        if (testContext == null) {
            testContext = new TestContext();
            context.set(testContext);
        }
        return testContext;
    }

    public static void reset() {
        context.remove();
    }

    // Getters and setters for page objects
    public LoginPage getLoginPage() {
        return loginPage;
    }

    public void setLoginPage(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    public ProductsPage getProductsPage() {
        return productsPage;
    }

    public void setProductsPage(ProductsPage productsPage) {
        this.productsPage = productsPage;
    }

    public CartPage getCartPage() {
        return cartPage;
    }

    public void setCartPage(CartPage cartPage) {
        this.cartPage = cartPage;
    }

    public CheckoutPage getCheckoutPage() {
        return checkoutPage;
    }

    public void setCheckoutPage(CheckoutPage checkoutPage) {
        this.checkoutPage = checkoutPage;
    }

    public CheckoutCompletePage getCheckoutCompletePage() {
        return checkoutCompletePage;
    }

    public void setCheckoutCompletePage(CheckoutCompletePage checkoutCompletePage) {
        this.checkoutCompletePage = checkoutCompletePage;
    }
}
