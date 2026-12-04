
package com.qatask.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qatask.utils.BaseTest;

public class ProductTests extends BaseTest {

    @Test
    public void productListingTest() {

        loginAsStandardUser();

        Assert.assertEquals(
                productsPage.getProductCount(),
                6
        );

        Assert.assertTrue(
                productsPage.getProductNames().contains(
                        "Sauce Labs Backpack"
                )
        );
    }

    @Test
    public void sortProductsByPriceLowToHighTest() {

        loginAsStandardUser();

        productsPage.sortPriceLowToHigh();

        List<Double> prices = productsPage.getProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {

            Assert.assertTrue(
                    prices.get(i) <= prices.get(i + 1),
                    "Products are not sorted from low to high"
            );
        }
    }
}

