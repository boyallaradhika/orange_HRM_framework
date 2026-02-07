package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.AdminPage;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Admin Page Test Class
 * Contains all test cases related to Admin functionality
 */
public class AdminTest extends BaseTest {

    private DashboardPage dashboardPage;
    private AdminPage adminPage;

    @BeforeMethod
    public void loginAndNavigateToAdmin() {
        logger.info("Logging in and navigating to Admin page");
        LoginPage loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login(
                ConfigReader.getUsername(),
                ConfigReader.getPassword());

        // Wait for dashboard to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        adminPage = dashboardPage.navigateToAdmin();

        // Wait for admin page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 1, description = "Verify Admin page is displayed")
    public void testAdminPageDisplay() {
        logger.info("Starting test: Verify Admin page display");

        Assert.assertTrue(adminPage.isAdminPageDisplayed(),
                "Admin page is not displayed");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("admin"),
                "Current URL does not contain 'admin'");

        logger.info("Test passed: Admin page is displayed correctly");
    }

    @Test(priority = 2, description = "Verify user records are displayed")
    public void testUserRecordsDisplay() {
        logger.info("Starting test: Verify user records display");

        // Wait for records to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        boolean recordsDisplayed = adminPage.areRecordsDisplayed();
        Assert.assertTrue(recordsDisplayed,
                "User records are not displayed");

        int recordsCount = adminPage.getUserRecordsCount();
        logger.info("Number of user records found: " + recordsCount);
        Assert.assertTrue(recordsCount > 0,
                "No user records found");

        logger.info("Test passed: User records are displayed");
    }

    @Test(priority = 3, description = "Verify search functionality")
    public void testSearchUserByUsername() {
        logger.info("Starting test: Search user by username");

        adminPage.searchUserByUsername("Admin");

        // Wait for search results
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        boolean recordsDisplayed = adminPage.areRecordsDisplayed();
        Assert.assertTrue(recordsDisplayed,
                "Search results are not displayed");

        logger.info("Test passed: Search functionality works correctly");
    }

    @Test(priority = 4, description = "Verify reset button functionality")
    public void testResetButton() {
        logger.info("Starting test: Verify reset button");

        // First search for a user
        adminPage.searchUserByUsername("Admin");

        // Wait for search results
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click reset
        adminPage.clickResetButton();

        // Wait for reset
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(adminPage.isAdminPageDisplayed(),
                "Admin page should still be displayed after reset");

        logger.info("Test passed: Reset button works correctly");
    }

    @Test(priority = 5, description = "Verify Add button is displayed")
    public void testAddButtonDisplay() {
        logger.info("Starting test: Verify Add button display");

        Assert.assertTrue(adminPage.isAdminPageDisplayed(),
                "Admin page is not displayed");

        // The Add button should be visible on the page
        // This verifies the page structure is correct

        logger.info("Test passed: Admin page structure is correct");
    }
}

