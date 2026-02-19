package com.stepdefinitons;

import io.cucumber.java.en.*;
import org.testng.Assert;
import com.Pages.*;
import com.Base.*;

public class WordPressSteps extends BaseCls {

	Homepage home;
	GetWordPressPage getPage;
	PhotoDirectoryPage photo;

	@Given("User launch WordPress site")
	public void launchSite() {
		setup();
		home = new Homepage(driver);

	}

	@Then("Verify title of the page")
	public void verifyTitle() {
		Assert.assertTrue(home.getTitle().contains("WordPress"),
				"Title does not contain WordPress");
	}

	@When("User mouse hover on Download & Extend and click Get WordPress")
	public void clickGetWordPress() {
		home.clickGetWordPress();
		getPage = new GetWordPressPage(driver);
	}

	@Then("Verify Get WordPress text")
	public void verifyText() {
		String heading = getPage.verifyText();
		Assert.assertTrue(heading.contains("Get WordPress"),
				"Heading is not matching. Actual: " + heading);
	}

	@When("User click on Community and click Photo Directory")
	public void clickPhotoDirectory() {
		home.clickPhotoDirectory();
		photo = new PhotoDirectoryPage(driver);
	}

	@And("User search image")
	public void searchImage() {
		photo.searchImage("Nature");
	}
	
	@Then("Verify images are displayed")
	public void verifyImages() {
		Assert.assertTrue(photo.isImageDisplayed(),
				"Images not displayed");
		exit();

	}

}