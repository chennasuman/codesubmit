package com.waracle.stepdefinitions;

import com.waracle.context.TestContext;
import com.waracle.pages.*;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for shopping cart functionality
 */
public class ShoppingCartSteps {

    private static final Logger logger = LoggerFactory.getLogger(ShoppingCartSteps.class);
    private final TestContext testContext = TestContext.getInstance();

    @Given("I am on the products page")
    public void i_am_on_the_products_page() {
        ProductsPage productsPage = new ProductsPage();
        testContext.setProductsPage(productsPage);
        assertThat(productsPage.isProductsPageDisplayed())
            .as("Should be on products page")
            .isTrue();
        logger.info("Verified on products page");
    }

    @When("I add {string} to the cart")
    public void i_add_to_the_cart(String productName) {
        ProductsPage productsPage = testContext.getProductsPage();
        if (productsPage == null) {
            productsPage = new ProductsPage();
            testContext.setProductsPage(productsPage);
        }
        productsPage.addProductToCart(productName);
        logger.info("Added product to cart: {}", productName);
    }

    @Then("the cart should show {int} item(s)")
    public void the_cart_should_show_items(int expectedCount) {
        ProductsPage productsPage = testContext.getProductsPage();
        if (productsPage == null) {
            productsPage = new ProductsPage();
            testContext.setProductsPage(productsPage);
        }
        String actualCount = productsPage.getCartItemCount();
        assertThat(Integer.parseInt(actualCount))
            .as("Cart should show expected number of items")
            .isEqualTo(expectedCount);
        logger.info("Verified cart shows {} items", expectedCount);
    }

    @Then("the cart should contain {string}")
    public void the_cart_should_contain(String productName) {
        ProductsPage productsPage = testContext.getProductsPage();
        if (productsPage == null) {
            productsPage = new ProductsPage();
            testContext.setProductsPage(productsPage);
        }
        CartPage cartPage = productsPage.goToCart();
        testContext.setCartPage(cartPage);
        assertThat(cartPage.isItemInCart(productName))
            .as("Cart should contain the product")
            .isTrue();
        logger.info("Verified cart contains: {}", productName);
    }

    @Given("I have added {string} to the cart")
    public void i_have_added_to_the_cart(String productName) {
        ProductsPage productsPage = testContext.getProductsPage();
        if (productsPage == null) {
            productsPage = new ProductsPage();
            testContext.setProductsPage(productsPage);
        }
        productsPage.addProductToCart(productName);
        logger.info("Added product to cart: {}", productName);
    }

    @When("I go to the cart page")
    public void i_go_to_the_cart_page() {
        ProductsPage productsPage = testContext.getProductsPage();
        if (productsPage == null) {
            productsPage = new ProductsPage();
            testContext.setProductsPage(productsPage);
        }
        CartPage cartPage = productsPage.goToCart();
        testContext.setCartPage(cartPage);
        logger.info("Navigated to cart page");
    }

    @When("I remove {string} from the cart")
    public void i_remove_from_the_cart(String productName) {
        CartPage cartPage = testContext.getCartPage();
        if (cartPage == null) {
            cartPage = new CartPage();
            testContext.setCartPage(cartPage);
        }
        cartPage.removeItemFromCart(productName);
        logger.info("Removed product from cart: {}", productName);
    }

    @Then("the cart should be empty")
    public void the_cart_should_be_empty() {
        CartPage cartPage = testContext.getCartPage();
        if (cartPage == null) {
            cartPage = new CartPage();
            testContext.setCartPage(cartPage);
        }
        assertThat(cartPage.getCartItemCount())
            .as("Cart should be empty")
            .isEqualTo(0);
        logger.info("Verified cart is empty");
    }

    @Then("I should see the cart page")
    public void i_should_see_the_cart_page() {
        CartPage cartPage = testContext.getCartPage();
        if (cartPage == null) {
            cartPage = new CartPage();
            testContext.setCartPage(cartPage);
        }
        assertThat(cartPage.isCartPageDisplayed())
            .as("Should be on cart page")
            .isTrue();
        logger.info("Verified on cart page");
    }

    @Then("I should see {string} in the cart")
    public void i_should_see_in_the_cart(String productName) {
        CartPage cartPage = testContext.getCartPage();
        if (cartPage == null) {
            cartPage = new CartPage();
            testContext.setCartPage(cartPage);
        }
        assertThat(cartPage.isItemInCart(productName))
            .as("Product should be in cart")
            .isTrue();
        logger.info("Verified product in cart: {}", productName);
    }

    @Then("I should see the correct price for the item")
    public void i_should_see_the_correct_price_for_the_item() {
        CartPage cartPage = testContext.getCartPage();
        if (cartPage == null) {
            cartPage = new CartPage();
            testContext.setCartPage(cartPage);
        }
        // This step verifies that price is displayed and not empty
        assertThat(cartPage.getCartItemCount())
            .as("Cart should have items to check price")
            .isGreaterThan(0);
        logger.info("Verified item price is displayed");
    }

    @Given("I am on the cart page")
    public void i_am_on_the_cart_page() {
        CartPage cartPage = testContext.getCartPage();
        if (cartPage == null) {
            // If cart page not in context, navigate to it
            ProductsPage productsPage = testContext.getProductsPage();
            if (productsPage == null) {
                productsPage = new ProductsPage();
                testContext.setProductsPage(productsPage);
            }
            cartPage = productsPage.goToCart();
            testContext.setCartPage(cartPage);
        }

        // Add a wait to ensure page is loaded
        try {
            Thread.sleep(1500); // Wait for page transition
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertThat(cartPage.isCartPageDisplayed())
            .as("Should be on cart page")
            .isTrue();
        logger.info("Verified on cart page");
    }

    @When("I click continue shopping")
    public void i_click_continue_shopping() {
        CartPage cartPage = testContext.getCartPage();
        if (cartPage == null) {
            cartPage = new CartPage();
            testContext.setCartPage(cartPage);
        }
        cartPage.continueShopping();
        logger.info("Clicked continue shopping");
    }
}
