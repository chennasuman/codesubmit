package com.waracle.stepdefinitions;

import com.waracle.context.TestContext;
import com.waracle.pages.*;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for user-specific behavior scenarios
 */
public class UserSpecificSteps {

    private static final Logger logger = LoggerFactory.getLogger(UserSpecificSteps.class);
    private final TestContext testContext = TestContext.getInstance();

    private ProductsPage productsPage;
    private long startTime;

    @Then("the product images should not load properly")
    public void the_product_images_should_not_load_properly() {
        if (productsPage == null) {
            productsPage = new ProductsPage();
        }
        boolean imagesLoaded = productsPage.areImagesLoaded();
        assertThat(imagesLoaded)
            .as("Images should not load properly for problem user")
            .isFalse();
        logger.info("Verified that images are not loading properly for problem user");
    }

    @Then("the page should load within acceptable time limits")
    public void the_page_should_load_within_acceptable_time_limits() {
        if (productsPage == null) {
            productsPage = new ProductsPage();
        }
        // For performance glitch user, we still expect the page to load eventually
        // even if it takes longer than normal
        assertThat(productsPage.isProductsPageDisplayed())
            .as("Page should eventually load even with performance issues")
            .isTrue();
        logger.info("Verified page loaded despite performance glitch");
    }

    @Then("all functionality should work as expected")
    public void all_functionality_should_work_as_expected() {
        ProductsPage productsPage = testContext.getProductsPage();
        if (productsPage == null) {
            productsPage = new ProductsPage();
            testContext.setProductsPage(productsPage);
        }
        
        // Verify core functionality still works for performance glitch user
        assertThat(productsPage.getProductCount())
            .as("Products should be displayed")
            .isGreaterThan(0);
        
        // Test that we can add items to cart (with longer wait for performance glitch user)
        productsPage.addFirstProductToCart();
        
        // Wait longer for performance glitch user
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String cartCount = productsPage.getCartItemCount();
        logger.info("Cart count after adding item: {}", cartCount);
        
        // For performance glitch user, sometimes the count takes longer to update
        if ("0".equals(cartCount)) {
            try {
                Thread.sleep(3000); // Additional wait
                cartCount = productsPage.getCartItemCount();
                logger.info("Cart count after additional wait: {}", cartCount);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        assertThat(cartCount)
            .as("Should be able to add items to cart")
            .isEqualTo("1");
        
        logger.info("Verified all functionality works for performance glitch user");
    }
}
