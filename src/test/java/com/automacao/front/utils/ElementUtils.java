package com.automacao.front.utils;

import com.automacao.front.factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementUtils {

    private WebDriver driver;

    public ElementUtils(WebDriver driver) {
        this.driver = driver;
    }

    public void click(By locator) {
        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

        wait.until(ExpectedConditions.visibilityOf(element));

        wait.until(ExpectedConditions.elementToBeClickable(element));

        try {

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            element.click();
        } catch (Exception e) {

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public void sendKeys(By locator, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement el = wait.until(ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOfElementLocated(locator)
            ));
            wait.until(ExpectedConditions.elementToBeClickable(el));

            el.clear();
            el.sendKeys(text);
        } catch (StaleElementReferenceException e) {

            WebElement el = driver.findElement(locator);
            el.clear();
            el.sendKeys(text);
        } catch (Exception e) {

            WebElement el = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value=arguments[1];", el, text
            );
        }
    }

}
