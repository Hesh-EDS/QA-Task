
package com.qatask.utils;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonMethods {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CommonMethods(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void click(By locator) {
        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    public void enterText(By locator, String value) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
        element.clear();
        element.sendKeys(value);
    }

    public String getText(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    public boolean isDisplayed(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).isDisplayed();
    }

    public int getElementCount(By locator) {
        return driver.findElements(locator).size();
    }

    public List<String> getTexts(By locator) {
        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(locator)
        );

        return driver.findElements(locator).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void selectByValue(By locator, String value) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
        new Select(element).selectByValue(value);
    }

    public void waitForUrlContains(String expectedText) {
        wait.until(
                ExpectedConditions.urlContains(expectedText)
        );
    }

    public void waitUntilInvisible(By locator) {
        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    public void waitForElementVisible(By locator) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    public void waitForText(By locator, String text) {
        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(locator, text)
        );
    }

    public void waitForAnyElementVisible(By firstLocator, By secondLocator) {
    wait.until(driver ->
            driver.findElements(firstLocator).stream()
                    .anyMatch(WebElement::isDisplayed)
            || driver.findElements(secondLocator).stream()
                    .anyMatch(WebElement::isDisplayed)
    );
}

}
