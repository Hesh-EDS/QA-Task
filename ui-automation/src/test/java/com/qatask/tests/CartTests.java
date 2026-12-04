
package com.qatask.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qatask.utils.BaseTest;

public class CartTests extends BaseTest {

    @Test
    public void addProductToCartTest() {

        loginAsStandardUser();

        productsPage.addBackpackToCart();
        productsPage.openCart();

        Assert.assertEquals(cartPage.getItemCount(), 1);

        Assert.assertTrue(
                cartPage.getItemNames().contains("Sauce Labs Backpack")
        );
    }

    @Test
    public void viewShoppingCartTest() {

        loginAsStandardUser();

        productsPage.addBackpackToCart();
        productsPage.openCart();

        Assert.assertEquals(
                cartPage.getItemNames().get(0),
                "Sauce Labs Backpack"
        );
    }

    @Test
    public void removeProductFromCartTest() {

        loginAsStandardUser();

        productsPage.addBackpackToCart();
        productsPage.openCart();

        cartPage.removeBackpack();

        Assert.assertEquals(cartPage.getItemCount(), 0);
    }

    @Test
    public void continueShoppingTest() {

        loginAsStandardUser();

        productsPage.addBackpackToCart();
        productsPage.openCart();

        cartPage.continueShopping();

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );
    }
}
