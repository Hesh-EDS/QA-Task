
package com.qatask.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qatask.utils.BaseTest;
import com.qatask.utils.User;

public class LoginTests extends BaseTest {

    @Test
    public void validLoginTest() {

        loginPage.login(
                User.STANDARD_USERNAME,
                User.STANDARD_PASSWORD
        );

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );
    }

    @Test
    public void invalidPasswordTest() {

        loginPage.login(
                User.STANDARD_USERNAME,
                "wrong_password"
        );

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Username and password do not match"
                )
        );
    }

    @Test
    public void emptyUsernameTest() {

        loginPage.login("", User.STANDARD_PASSWORD);

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Username is required"
                )
        );
    }

    @Test
    public void emptyPasswordTest() {

        loginPage.login(User.STANDARD_USERNAME, "");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Password is required"
                )
        );
    }

    @Test
    public void lockedUserTest() {

        loginPage.login(
                User.LOCKED_USERNAME,
                User.LOCKED_PASSWORD
        );

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Sorry, this user has been locked out"
                )
        );
    }

    @Test
    public void logoutTest() {

        loginPage.login(
                User.STANDARD_USERNAME,
                User.STANDARD_PASSWORD
        );

        loginPage.logout();

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Login page was not displayed after logout"
        );
    }
}
