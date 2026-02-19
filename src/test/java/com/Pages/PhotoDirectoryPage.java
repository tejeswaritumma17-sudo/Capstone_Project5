package com.Pages;

import org.openqa.selenium.*;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import java.util.List;

public class PhotoDirectoryPage {

    WebDriver driver;
    WebDriverWait wait;

    public PhotoDirectoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }
    By searchBox = By.xpath("//input[@placeholder='Search photos']");
    By resultImages = By.cssSelector("main img");
    
    public void searchImage(String keyword) {
        wait.until(ExpectedConditions.urlContains("/photos"));
        WebElement search = wait.until(
                ExpectedConditions.elementToBeClickable(searchBox));
        search.clear();
        search.sendKeys(keyword);
        search.sendKeys(Keys.ENTER);
        wait.until(ExpectedConditions.urlContains("search"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultImages));
    }
    public boolean isImageDisplayed() {
        List<WebElement> images = driver.findElements(resultImages);
        System.out.println("Result Images Count: " + images.size());
        return images.size() > 0;
    }

}