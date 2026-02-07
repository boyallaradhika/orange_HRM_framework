package com.orangehrm.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.orangehrm.utils.DriverFactory;
import com.orangehrm.utils.ElementUtils;
import com.orangehrm.utils.ExtentReportManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Listener
 * Implements test execution lifecycle hooks
 */
public class TestListener implements ITestListener {

    private static ExtentReports extentReports;

    @Override
    public void onStart(ITestContext context) {
        extentReports = ExtentReportManager.createInstance();
        System.out.println("Test Suite Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extentReports != null) {
            extentReports.flush();
        }
        System.out.println("Test Suite Finished: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extentReports.createTest(result.getMethod().getMethodName(),
                result.getMethod().getDescription());
        ExtentReportManager.setExtentTest(test);
        System.out.println("Test Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.getExtentTest().log(Status.PASS,
                "Test Passed: " + result.getMethod().getMethodName());
        System.out.println("Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.getExtentTest().log(Status.FAIL,
                "Test Failed: " + result.getMethod().getMethodName());
        ExtentReportManager.getExtentTest().log(Status.FAIL, result.getThrowable());

        // Take screenshot on failure
        try {
            String screenshotPath = ElementUtils.takeScreenshot(
                    DriverFactory.getDriver(),
                    result.getMethod().getMethodName());
            if (screenshotPath != null) {
                ExtentReportManager.getExtentTest().addScreenCaptureFromPath(screenshotPath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Test Failed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getExtentTest().log(Status.SKIP,
                "Test Skipped: " + result.getMethod().getMethodName());
        System.out.println("Test Skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not implemented
    }
}

