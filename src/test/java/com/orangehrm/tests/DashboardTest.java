package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Dashboard Test Class
 * Contains all test cases related to dashboard functionality
 */
public class DashboardTest extends BaseTest {

    private DashboardPage dashboardPage;

    @BeforeMethod
    public void login() {
        logger.info("Logging in before dashboard tests");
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
    }

    @Test(priority = 1, description = "Verify dashboard is displayed after login")
    public void testDashboardDisplay() {
        logger.info("Starting test: Verify dashboard display");

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard is not displayed");
        Assert.assertEquals(dashboardPage.getDashboardHeaderText(), "Dashboard",
                "Dashboard header text mismatch");

        logger.info("Test passed: Dashboard is displayed correctly");
    }

    @Test(priority = 2, description = "Verify menu items are displayed")
    public void testMenuItemsDisplay() {
        logger.info("Starting test: Verify menu items display");

        int menuCount = dashboardPage.getMenuItemsCount();
        Assert.assertTrue(menuCount > 0, "No menu items are displayed");

        logger.info("Test passed: Menu items are displayed. Count: " + menuCount);
    }

    @Test(priority = 3, description = "Verify navigation to Admin menu")
    public void testNavigateToAdmin() {
        logger.info("Starting test: Navigate to Admin menu");

        dashboardPage.navigateToAdmin();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("admin"),
                "Admin page URL does not contain 'admin'");

        logger.info("Test passed: Successfully navigated to Admin menu");
    }

    @Test(priority = 4, description = "Verify navigation to PIM menu")
    public void testNavigateToPIM() {
        logger.info("Starting test: Navigate to PIM menu");

        dashboardPage.navigateToPIM();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("pim"),
                "PIM page URL does not contain 'pim'");

        logger.info("Test passed: Successfully navigated to PIM menu");
    }

    @Test(priority = 5, description = "Verify navigation to My Info menu")
    public void testNavigateToMyInfo() {
        logger.info("Starting test: Navigate to My Info menu");

        dashboardPage.navigateToMyInfo();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("pim/viewPersonalDetails"),
                "My Info page URL is incorrect");

        logger.info("Test passed: Successfully navigated to My Info menu");
    }
}

