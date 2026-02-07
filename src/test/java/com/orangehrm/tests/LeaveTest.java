package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LeavePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Leave Page Test Class
 * Contains all test cases related to Leave functionality
 */
public class LeaveTest extends BaseTest {

    private DashboardPage dashboardPage;
    private LeavePage leavePage;

    @BeforeMethod
    public void loginAndNavigateToLeave() {
        logger.info("Logging in and navigating to Leave page");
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

        leavePage = dashboardPage.navigateToLeave();

        // Wait for Leave page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 1, description = "Verify Leave page is displayed")
    public void testLeavePageDisplay() {
        logger.info("Starting test: Verify Leave page display");

        Assert.assertTrue(leavePage.isLeavePageDisplayed(),
                "Leave page is not displayed");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("leave"),
                "Current URL does not contain 'leave'");

        logger.info("Test passed: Leave page is displayed correctly");
    }

    @Test(priority = 2, description = "Verify Apply tab navigation")
    public void testApplyTabNavigation() {
        logger.info("Starting test: Navigate to Apply tab");

        leavePage.clickApplyTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("applyLeave"),
                "URL does not contain 'applyLeave'");

        logger.info("Test passed: Successfully navigated to Apply tab");
    }

    @Test(priority = 3, description = "Verify My Leave tab navigation")
    public void testMyLeaveTabNavigation() {
        logger.info("Starting test: Navigate to My Leave tab");

        leavePage.clickMyLeaveTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("viewMyLeaveList"),
                "URL does not contain 'viewMyLeaveList'");

        logger.info("Test passed: Successfully navigated to My Leave tab");
    }

    @Test(priority = 4, description = "Verify Leave List tab navigation")
    public void testLeaveListTabNavigation() {
        logger.info("Starting test: Navigate to Leave List tab");

        leavePage.clickLeaveListTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("viewLeaveList"),
                "URL does not contain 'viewLeaveList'");

        logger.info("Test passed: Successfully navigated to Leave List tab");
    }

    @Test(priority = 5, description = "Verify Assign Leave tab navigation")
    public void testAssignLeaveTabNavigation() {
        logger.info("Starting test: Navigate to Assign Leave tab");

        leavePage.clickAssignLeaveTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("assignLeave"),
                "URL does not contain 'assignLeave'");

        logger.info("Test passed: Successfully navigated to Assign Leave tab");
    }
}

