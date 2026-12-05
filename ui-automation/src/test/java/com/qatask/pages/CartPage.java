
package com.qatask.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;

import com.qatask.elements.CartPageElements;
import com.qatask.elements.ProductsPageElements;
import com.qatask.utils.CommonMethods;

public class CartPage {

    private final CommonMethods common;

    public CartPage(WebDriver driver) {
        this.common = new CommonMethods(driver);
    }

    public List<String> getItemNames() {
        return common.getTexts(CartPageElements.ITEM_NAMES);
    }

    public int getItemCount() {
        return common.getElementCount(CartPageElements.CART_ITEMS);
    }

    public void removeBackpack() {
        common.click(CartPageElements.REMOVE_BACKPACK);
        common.waitUntilInvisible(CartPageElements.REMOVE_BACKPACK);
    }

    public void continueShopping() {
        common.click(CartPageElements.CONTINUE_SHOPPING);
        common.waitForUrlContains("inventory.html");
        common.waitForText(ProductsPageElements.PAGE_TITLE, "Products");
    }

    public void checkout() {
        common.click(CartPageElements.CHECKOUT);
        common.waitForUrlContains("checkout-step-one.html");
    }
}
