package com.qatask.elements;

import org.openqa.selenium.By;

public class CartPageElements {
    public static final By CART_ITEMS = By.className("cart_item");
    public static final By ITEM_NAMES = By.className("inventory_item_name");
    public static final By CART_BADGE = By.className("shopping_cart_badge");
    public static final By REMOVE_BACKPACK =
            By.cssSelector("[data-test='remove-sauce-labs-backpack']");
    public static final By CONTINUE_SHOPPING =
            By.cssSelector("[data-test='continue-shopping']");
    public static final By CHECKOUT =
            By.cssSelector("[data-test='checkout']");
}
