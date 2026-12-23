package com.SeleniumUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utility {

    public static WebDriver driver;
    public static WebDriverWait wait;

    // Browser startup
    public static void startup(String browser) {

        if(browser.equalsIgnoreCase("ch")) {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open URL
    public static void openURL(String url) {
        driver.get(url);
    }

    // Click
    public static void click(By locator) {

        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        );

        element.click();
    }
    public static void hover(By locator) {
        new Actions(driver).moveToElement(getElement(locator)).perform();
    }
    // Send Keys
    public static void sendKeys(By locator, String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
            .sendKeys(value);
    }

    // Get Element
    public static WebElement getElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Scroll
    public static void scrollToElement(By locator) {
        new Actions(driver).scrollToElement(getElement(locator)).perform();
    }

    // Close Browser
    public static void closeBrowser() {
        if(driver != null) {
            driver.quit();
        }
    }
}
