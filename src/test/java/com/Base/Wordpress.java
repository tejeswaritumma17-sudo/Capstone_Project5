package com.Base;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.Pages.*;

public class Wordpress extends BaseCls{

  @Test
    public void verifyWordPressFunctionalities() {

        setup();

        Homepage home = new Homepage(driver);

        Assert.assertTrue(home.getTitle().contains("WordPress"),
                "Title does not contain WordPress");
        home.clickGetWordPress();

        GetWordPressPage getPage = new GetWordPressPage(driver);

        String heading = getPage.verifyText();

        Assert.assertTrue(heading.contains("Get WordPress"),
                "Get WordPress heading mismatch");
        driver.navigate().back();
        home.clickPhotoDirectory();
        
        PhotoDirectoryPage photo = new PhotoDirectoryPage(driver);
        photo.searchImage("Lakes");
        Assert.assertTrue(photo.isImageDisplayed(),
                "Images are not displayed");
        exit();

    }


}

