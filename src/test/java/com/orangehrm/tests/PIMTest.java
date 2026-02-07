package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.PIMPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * PIM Page Test Class
 * Contains all test cases related to PIM functionality
 */
public class PIMTest extends BaseTest {

    private DashboardPage dashboardPage;
    private PIMPage pimPage;

    @BeforeMethod
    public void loginAndNavigateToPIM() {
        logger.info("Logging in and navigating to PIM page");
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

        pimPage = dashboardPage.navigateToPIM();

        // Wait for PIM page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 1, description = "Verify PIM page is displayed")
    public void testPIMPageDisplay() {
        logger.info("Starting test: Verify PIM page display");

        Assert.assertTrue(pimPage.isPIMPageDisplayed(),
                "PIM page is not displayed");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("pim"),
                "Current URL does not contain 'pim'");

        logger.info("Test passed: PIM page is displayed correctly");
    }

    @Test(priority = 2, description = "Verify employee records are displayed")
    public void testEmployeeRecordsDisplay() {
        logger.info("Starting test: Verify employee records display");

        // Wait for records to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        boolean recordsDisplayed = pimPage.areEmployeeRecordsDisplayed();
        Assert.assertTrue(recordsDisplayed,
                "Employee records are not displayed");

        int recordsCount = pimPage.getEmployeeRecordsCount();
        logger.info("Number of employee records found: " + recordsCount);
        Assert.assertTrue(recordsCount > 0,
                "No employee records found");

        logger.info("Test passed: Employee records are displayed");
    }

    @Test(priority = 3, description = "Verify Add Employee tab navigation")
    public void testAddEmployeeTabNavigation() {
        logger.info("Starting test: Navigate to Add Employee tab");

        pimPage.clickAddEmployeeTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("addEmployee"),
                "URL does not contain 'addEmployee'");

        logger.info("Test passed: Successfully navigated to Add Employee tab");
    }

    @Test(priority = 4, description = "Verify Employee List tab navigation")
    public void testEmployeeListTabNavigation() {
        logger.info("Starting test: Navigate to Employee List tab");

        // First go to Add Employee
        pimPage.clickAddEmployeeTab();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Then back to Employee List
        pimPage.clickEmployeeListTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("viewEmployeeList"),
                "URL does not contain 'viewEmployeeList'");

        logger.info("Test passed: Successfully navigated to Employee List tab");
    }

    @Test(priority = 5, description = "Verify reset button functionality")
    public void testResetButton() {
        logger.info("Starting test: Verify reset button");

        // Make sure we're on employee list
        pimPage.clickEmployeeListTab();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click reset
        pimPage.clickResetButton();

        // Wait for reset
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(pimPage.isPIMPageDisplayed(),
                "PIM page should still be displayed after reset");

        logger.info("Test passed: Reset button works correctly");
    }
}

