package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.MyInfoPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * My Info Page Test Class
 * Contains all test cases related to My Info functionality
 */
public class MyInfoTest extends BaseTest {

    private DashboardPage dashboardPage;
    private MyInfoPage myInfoPage;

    @BeforeMethod
    public void loginAndNavigateToMyInfo() {
        logger.info("Logging in and navigating to My Info page");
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

        myInfoPage = dashboardPage.navigateToMyInfo();

        // Wait for My Info page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 1, description = "Verify My Info page is displayed")
    public void testMyInfoPageDisplay() {
        logger.info("Starting test: Verify My Info page display");

        Assert.assertTrue(myInfoPage.isMyInfoPageDisplayed(),
                "My Info page is not displayed");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("pim/viewPersonalDetails"),
                "Current URL does not contain 'pim/viewPersonalDetails'");

        logger.info("Test passed: My Info page is displayed correctly");
    }

    @Test(priority = 2, description = "Verify personal details are displayed")
    public void testPersonalDetailsDisplay() {
        logger.info("Starting test: Verify personal details display");

        String firstName = myInfoPage.getFirstName();
        String lastName = myInfoPage.getLastName();

        Assert.assertNotNull(firstName, "First name should not be null");
        Assert.assertNotNull(lastName, "Last name should not be null");

        logger.info("First Name: " + firstName);
        logger.info("Last Name: " + lastName);

        logger.info("Test passed: Personal details are displayed");
    }

    @Test(priority = 3, description = "Verify Contact Details tab navigation")
    public void testContactDetailsTabNavigation() {
        logger.info("Starting test: Navigate to Contact Details tab");

        myInfoPage.clickContactDetailsTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("contactDetails"),
                "URL does not contain 'contactDetails'");

        logger.info("Test passed: Successfully navigated to Contact Details tab");
    }

    @Test(priority = 4, description = "Verify Emergency Contacts tab navigation")
    public void testEmergencyContactsTabNavigation() {
        logger.info("Starting test: Navigate to Emergency Contacts tab");

        myInfoPage.clickEmergencyContactsTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("viewEmergencyContacts"),
                "URL does not contain 'viewEmergencyContacts'");

        logger.info("Test passed: Successfully navigated to Emergency Contacts tab");
    }

    @Test(priority = 5, description = "Verify Job tab navigation")
    public void testJobTabNavigation() {
        logger.info("Starting test: Navigate to Job tab");

        myInfoPage.clickJobTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("job"),
                "URL does not contain 'job'");

        logger.info("Test passed: Successfully navigated to Job tab");
    }

    @Test(priority = 6, description = "Verify Qualifications tab navigation")
    public void testQualificationsTabNavigation() {
        logger.info("Starting test: Navigate to Qualifications tab");

        myInfoPage.clickQualificationsTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("viewQualifications"),
                "URL does not contain 'viewQualifications'");

        logger.info("Test passed: Successfully navigated to Qualifications tab");
    }
}

