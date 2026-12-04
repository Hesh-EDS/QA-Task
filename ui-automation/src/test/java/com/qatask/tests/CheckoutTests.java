
package com.qatask.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qatask.utils.BaseTest;

public class CheckoutTests extends BaseTest {

    @Test
    public void emptyCheckoutFormTest() {

        loginAsStandardUser();

        productsPage.addBackpackToCart();
        productsPage.openCart();
        cartPage.checkout();

        checkoutPage.continueToOverview();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: First Name is required"
        );
    }

    @Test
    public void completeCheckoutTest() {

        loginAsStandardUser();

        productsPage.addBackpackToCart();
        productsPage.openCart();
        cartPage.checkout();

        checkoutPage.enterCustomerDetails(
                "John",
                "Smith",
                "10001"
        );

        checkoutPage.continueToOverview();

        Assert.assertTrue(
                checkoutPage.isOverviewDisplayed(),
                "Checkout overview was not displayed"
        );

        checkoutPage.finishOrder();

        Assert.assertEquals(
                checkoutPage.getCompleteMessage(),
                "Thank you for your order!"
        );

        checkoutPage.backToProducts();

        productsPage.waitForProductsPage();

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );
    }
}
