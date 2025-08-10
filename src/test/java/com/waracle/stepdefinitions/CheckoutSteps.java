package com.waracle.stepdefinitions;

import com.waracle.context.TestContext;
import com.waracle.pages.*;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for checkout process functionality
 */
public class CheckoutSteps {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutSteps.class);
    private final TestContext testContext = TestContext.getInstance();

    @When("I proceed to checkout")
    public void i_proceed_to_checkout() {
        // Get cartPage from shared context or create new one
        CartPage cartPage = testContext.getCartPage();
        if (cartPage == null) {
            cartPage = new CartPage();
            testContext.setCartPage(cartPage);
        }
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        testContext.setCheckoutPage(checkoutPage);
        logger.info("Proceeded to checkout");
    }

    @When("I fill in checkout information with {string}, {string}, and {string}")
    public void i_fill_in_checkout_information_with_and(String firstName, String lastName, String postalCode) {
        CheckoutPage checkoutPage = testContext.getCheckoutPage();
        checkoutPage.fillCheckoutInformation(firstName, lastName, postalCode);
        logger.info("Filled checkout information: {} {} {}", firstName, lastName, postalCode);
    }

    @When("I continue to overview")
    public void i_continue_to_overview() {
        CheckoutPage checkoutPage = testContext.getCheckoutPage();
        checkoutPage.clickContinue();
        logger.info("Continued to checkout overview");
    }

    @When("I finish the checkout")
    public void i_finish_the_checkout() {
        CheckoutPage checkoutPage = testContext.getCheckoutPage();
        CheckoutCompletePage checkoutCompletePage = checkoutPage.finishCheckout();
        testContext.setCheckoutCompletePage(checkoutCompletePage);
        logger.info("Finished checkout");
    }

    @Then("I should see the checkout complete page")
    public void i_should_see_the_checkout_complete_page() {
        CheckoutCompletePage checkoutCompletePage = testContext.getCheckoutCompletePage();
        assertThat(checkoutCompletePage.isCheckoutCompletePageDisplayed())
            .as("Should be on checkout complete page")
            .isTrue();
        logger.info("Verified on checkout complete page");
    }

    @Then("I should see the order confirmation message")
    public void i_should_see_the_order_confirmation_message() {
        CheckoutCompletePage checkoutCompletePage = testContext.getCheckoutCompletePage();
        assertThat(checkoutCompletePage.isOrderConfirmed())
            .as("Order should be confirmed")
            .isTrue();
        logger.info("Verified order confirmation message");
    }

    @When("I cancel the checkout")
    public void i_cancel_the_checkout() {
        CheckoutPage checkoutPage = testContext.getCheckoutPage();
        checkoutPage.clickCancel();
        logger.info("Cancelled checkout");
    }

    @Then("I should be redirected to the cart page")
    public void i_should_be_redirected_to_the_cart_page() {
        CartPage cartPage = testContext.getCartPage();
        assertThat(cartPage.isCartPageDisplayed())
            .as("Should be redirected to cart page")
            .isTrue();
        logger.info("Verified redirected to cart page");
    }

    @Then("I should see the checkout overview page")
    public void i_should_see_the_checkout_overview_page() {
        CheckoutPage checkoutPage = testContext.getCheckoutPage();
        assertThat(checkoutPage.isCheckoutStepTwoDisplayed())
            .as("Should be on checkout overview page")
            .isTrue();
        logger.info("Verified on checkout overview page");
    }

    @Then("I should see the items in my order")
    public void i_should_see_the_items_in_my_order() {
        CheckoutPage checkoutPage = testContext.getCheckoutPage();
        assertThat(checkoutPage.getCheckoutItemNames())
            .as("Should see items in order")
            .isNotEmpty();
        logger.info("Verified items are displayed in order summary");
    }

    @Then("I should see the total price including tax")
    public void i_should_see_the_total_price_including_tax() {
        CheckoutPage checkoutPage = testContext.getCheckoutPage();
        String total = checkoutPage.getTotal();
        assertThat(total)
            .as("Total price should be displayed")
            .isNotEmpty()
            .contains("Total:");
        logger.info("Verified total price with tax is displayed: {}", total);
    }

    @Then("I can return to products page")
    public void i_can_return_to_products_page() {
        CheckoutCompletePage checkoutCompletePage = testContext.getCheckoutCompletePage();
        ProductsPage productsPage = checkoutCompletePage.goBackToProducts();
        assertThat(productsPage.isProductsPageDisplayed())
            .as("Should return to products page")
            .isTrue();
        logger.info("Successfully returned to products page");
    }
}
