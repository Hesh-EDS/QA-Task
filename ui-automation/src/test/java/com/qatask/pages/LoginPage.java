
package com.qatask.pages;

import org.openqa.selenium.WebDriver;

import com.qatask.elements.LoginPageElements;
import com.qatask.utils.CommonMethods;

public class LoginPage {

    private final CommonMethods common;

    public LoginPage(WebDriver driver) {
        this.common = new CommonMethods(driver);
    }

    public boolean isLoginPageDisplayed() {
        return common.isDisplayed(LoginPageElements.USERNAME);
    }

    public void login(String username, String password) {
        common.enterText(LoginPageElements.USERNAME, username);
        common.enterText(LoginPageElements.PASSWORD, password);
        common.click(LoginPageElements.LOGIN_BUTTON);
    }

    public String getErrorMessage() {
        return common.getText(LoginPageElements.ERROR_MESSAGE);
    }

    public void logout() {
        common.click(LoginPageElements.MENU_BUTTON);
        common.click(LoginPageElements.LOGOUT_LINK);
        common.waitForElementVisible(LoginPageElements.USERNAME);
    }
}
