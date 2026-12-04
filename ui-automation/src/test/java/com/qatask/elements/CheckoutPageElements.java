package com.qatask.elements;

import org.openqa.selenium.By;

public class CheckoutPageElements {
    public static final By FIRST_NAME = By.id("first-name");
    public static final By LAST_NAME = By.id("last-name");
    public static final By POSTAL_CODE = By.id("postal-code");
    public static final By CONTINUE =
            By.cssSelector("[data-test='continue']");
    public static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
    public static final By OVERVIEW = By.className("summary_info");
    public static final By FINISH =
            By.cssSelector("[data-test='finish']");
    public static final By COMPLETE_HEADER =
            By.cssSelector("[data-test='complete-header']");
    public static final By BACK_HOME =
            By.cssSelector("[data-test='back-to-products']");
}
