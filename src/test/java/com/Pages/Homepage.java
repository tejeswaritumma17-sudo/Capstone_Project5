package com.Pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.interactions.Actions;

import com.Base.BaseCls;

public class Homepage extends BaseCls {

	WebDriver driver;
	Actions action;

	public Homepage(WebDriver driver) {
		this.driver = driver;
		action = new Actions(driver);
	}
	
	By downloadMenu = By.linkText("Extend");
	By getWordPress = By.linkText("Get WordPress");
	By community = By.linkText("Community");
	By photoDirectory = By.linkText("Photo Directory");
	
	public String getTitle() {
		return driver.getTitle();
	}
	public void clickGetWordPress() {
		action.moveToElement(driver.findElement(downloadMenu))
				.perform();
		driver.findElement(getWordPress).click();
	}
	public void clickPhotoDirectory() {
		driver.findElement(community).click();
		driver.findElement(photoDirectory).click();
	}

}