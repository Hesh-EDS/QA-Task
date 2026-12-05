
package com.qatask.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;

import com.qatask.elements.CartPageElements;
import com.qatask.elements.ProductsPageElements;
import com.qatask.utils.CommonMethods;

public class ProductsPage {

    private final CommonMethods common;

    public ProductsPage(WebDriver driver) {
        this.common = new CommonMethods(driver);
    }

    public String getPageTitle() {
        return common.getText(ProductsPageElements.PAGE_TITLE);
    }

    public int getProductCount() {
        return common.getElementCount(ProductsPageElements.PRODUCT_ITEMS);
    }

    public List<String> getProductNames() {
        return common.getTexts(ProductsPageElements.PRODUCT_NAMES);
    }

    public void addBackpackToCart() {
        common.click(ProductsPageElements.ADD_BACKPACK);
        common.waitForElementVisible(CartPageElements.CART_BADGE);
    }

    public void openCart() {
        common.click(ProductsPageElements.CART_LINK);
        common.waitForUrlContains("cart.html");
        common.waitForElementVisible(CartPageElements.CART_ITEMS);
    }

    public void sortPriceLowToHigh() {
        common.selectByValue(ProductsPageElements.SORT_DROPDOWN, "lohi");
    }

    public List<Double> getProductPrices() {
        List<String> priceTexts =
                common.getTexts(ProductsPageElements.PRODUCT_PRICES);

        List<Double> prices = new ArrayList<>();

        for (String price : priceTexts) {
            prices.add(Double.parseDouble(price.replace("$", "")));
        }

        return prices;
    }

    public void waitForProductsPage() {
        common.waitForUrlContains("inventory.html");
    }
}
