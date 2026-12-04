
package com.qatask.elements;

import org.openqa.selenium.By;

public class LoginPageElements {

    public static final By USERNAME =
            By.id("user-name");

    public static final By PASSWORD =
            By.id("password");

    public static final By LOGIN_BUTTON =
            By.id("login-button");

    public static final By PRODUCTS_TITLE =
            By.className("title");

    public static final By ERROR_MESSAGE =
            By.cssSelector("[data-test='error']");

    public static final By MENU_BUTTON =
            By.id("react-burger-menu-btn");

    public static final By LOGOUT_LINK =
            By.id("logout_sidebar_link");
}
