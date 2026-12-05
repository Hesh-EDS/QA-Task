
package com.qatask.pages;

import org.openqa.selenium.WebDriver;

import com.qatask.elements.CheckoutPageElements;
import com.qatask.utils.CommonMethods;

public class CheckoutPage {

    private final CommonMethods common;

    public CheckoutPage(WebDriver driver) {
        this.common = new CommonMethods(driver);
    }

    public void enterCustomerDetails(
            String firstName,
            String lastName,
            String postalCode) {

        common.enterText(CheckoutPageElements.FIRST_NAME, firstName);
        common.enterText(CheckoutPageElements.LAST_NAME, lastName);
        common.enterText(CheckoutPageElements.POSTAL_CODE, postalCode);
    }

    public void continueToOverview() {
        common.click(CheckoutPageElements.CONTINUE);

        common.waitForAnyElementVisible(
                CheckoutPageElements.ERROR_MESSAGE,
                CheckoutPageElements.OVERVIEW
        );
    }

    public String getErrorMessage() {
        return common.getText(CheckoutPageElements.ERROR_MESSAGE);
    }

    public boolean isOverviewDisplayed() {
        return common.isDisplayed(CheckoutPageElements.OVERVIEW);
    }

    public void finishOrder() {
        common.click(CheckoutPageElements.FINISH);
    }

    public String getCompleteMessage() {
        return common.getText(CheckoutPageElements.COMPLETE_HEADER);
    }

    public void backToProducts() {
        common.click(CheckoutPageElements.BACK_HOME);
        common.waitForUrlContains("inventory.html");
    }
}
