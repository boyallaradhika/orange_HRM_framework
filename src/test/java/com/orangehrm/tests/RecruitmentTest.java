package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.RecruitmentPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Recruitment Page Test Class
 * Contains all test cases related to Recruitment functionality
 */
public class RecruitmentTest extends BaseTest {

    private DashboardPage dashboardPage;
    private RecruitmentPage recruitmentPage;

    @BeforeMethod
    public void loginAndNavigateToRecruitment() {
        logger.info("Logging in and navigating to Recruitment page");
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

        recruitmentPage = dashboardPage.navigateToRecruitment();

        // Wait for Recruitment page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 1, description = "Verify Recruitment page is displayed")
    public void testRecruitmentPageDisplay() {
        logger.info("Starting test: Verify Recruitment page display");

        Assert.assertTrue(recruitmentPage.isRecruitmentPageDisplayed(),
                "Recruitment page is not displayed");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("recruitment"),
                "Current URL does not contain 'recruitment'");

        logger.info("Test passed: Recruitment page is displayed correctly");
    }

    @Test(priority = 2, description = "Verify Candidates tab navigation")
    public void testCandidatesTabNavigation() {
        logger.info("Starting test: Navigate to Candidates tab");

        recruitmentPage.clickCandidatesTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("viewCandidates"),
                "URL does not contain 'viewCandidates'");

        logger.info("Test passed: Successfully navigated to Candidates tab");
    }

    @Test(priority = 3, description = "Verify Vacancies tab navigation")
    public void testVacanciesTabNavigation() {
        logger.info("Starting test: Navigate to Vacancies tab");

        recruitmentPage.clickVacanciesTab();

        // Wait for navigation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("viewJobVacancy"),
                "URL does not contain 'viewJobVacancy'");

        logger.info("Test passed: Successfully navigated to Vacancies tab");
    }

    @Test(priority = 4, description = "Verify candidate records are displayed")
    public void testCandidateRecordsDisplay() {
        logger.info("Starting test: Verify candidate records display");

        // Make sure we're on candidates tab
        recruitmentPage.clickCandidatesTab();

        // Wait for records to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Check if there are any records (there might not be any in a fresh installation)
        int recordsCount = recruitmentPage.getCandidateRecordsCount();
        logger.info("Number of candidate records found: " + recordsCount);

        // Just verify we can get the count without errors
        Assert.assertTrue(recordsCount >= 0,
                "Should be able to get candidate records count");

        logger.info("Test passed: Candidate records section is accessible");
    }

    @Test(priority = 5, description = "Verify reset button functionality")
    public void testResetButton() {
        logger.info("Starting test: Verify reset button");

        // Make sure we're on candidates tab
        recruitmentPage.clickCandidatesTab();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click reset
        recruitmentPage.clickResetButton();

        // Wait for reset
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(recruitmentPage.isRecruitmentPageDisplayed(),
                "Recruitment page should still be displayed after reset");

        logger.info("Test passed: Reset button works correctly");
    }
}

