package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login Test Class
 * Contains all test cases related to login functionality
 */
public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Verify login with valid credentials")
    public void testLoginWithValidCredentials() {
        logger.info("Starting test: Login with valid credentials");

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");

        DashboardPage dashboardPage = loginPage.login(
                ConfigReader.getUsername(),
                ConfigReader.getPassword());

        // Wait for dashboard to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard is not displayed after successful login");
        Assert.assertEquals(dashboardPage.getDashboardHeaderText(), "Dashboard",
                "Dashboard header text mismatch");

        logger.info("Test passed: Login successful with valid credentials");
    }

    @Test(priority = 2, description = "Verify login with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        logger.info("Starting test: Login with invalid credentials");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("InvalidUser");
        loginPage.enterPassword("InvalidPassword");
        loginPage.clickLoginButton();

        // Wait for error message
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message is not displayed for invalid credentials");
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials",
                "Error message text mismatch");

        logger.info("Test passed: Error message displayed for invalid credentials");
    }

    @Test(priority = 3, description = "Verify login with empty username")
    public void testLoginWithEmptyUsername() {
        logger.info("Starting test: Login with empty username");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword(ConfigReader.getPassword());
        loginPage.clickLoginButton();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should remain displayed when username is empty");

        logger.info("Test passed: Login prevented with empty username");
    }

    @Test(priority = 4, description = "Verify login with empty password")
    public void testLoginWithEmptyPassword() {
        logger.info("Starting test: Login with empty password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(ConfigReader.getUsername());
        loginPage.enterPassword("");
        loginPage.clickLoginButton();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should remain displayed when password is empty");

        logger.info("Test passed: Login prevented with empty password");
    }

    @Test(priority = 5, description = "Verify logout functionality")
    public void testLogout() {
        logger.info("Starting test: Logout functionality");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = loginPage.login(
                ConfigReader.getUsername(),
                ConfigReader.getPassword());

        // Wait for dashboard to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard is not displayed");

        LoginPage logoutPage = dashboardPage.logout();

        // Wait for logout
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(logoutPage.isLoginPageDisplayed(),
                "Login page is not displayed after logout");

        logger.info("Test passed: Logout successful");
    }
}

