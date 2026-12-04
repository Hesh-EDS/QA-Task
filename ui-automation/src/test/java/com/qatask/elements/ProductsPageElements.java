package com.qatask.elements;

import org.openqa.selenium.By;

public class ProductsPageElements {
    public static final By PAGE_TITLE = By.className("title");
    public static final By PRODUCT_ITEMS = By.className("inventory_item");
    public static final By PRODUCT_NAMES = By.className("inventory_item_name");
    public static final By PRODUCT_PRICES = By.className("inventory_item_price");
    public static final By SORT_DROPDOWN = By.className("product_sort_container");
    public static final By CART_LINK = By.className("shopping_cart_link");
    public static final By ADD_BACKPACK =
            By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");
}
