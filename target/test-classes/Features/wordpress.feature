Feature: WordPress Functionality
Scenario: Verify WordPress Functionalities
  Given User launch WordPress site
  Then Verify title of the page
  When User mouse hover on Download & Extend and click Get WordPress
  Then Verify Get WordPress text
  When User click on Community and click Photo Directory
  And User search image
  Then Verify images are displayed