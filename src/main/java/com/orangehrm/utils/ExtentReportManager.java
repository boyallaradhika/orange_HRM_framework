package com.orangehrm.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

/**
 * Extent Report Manager
 * Manages ExtentReports for test reporting
 */
public class ExtentReportManager {

    private static ExtentReports extentReports;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    /**
     * Initialize Extent Reports
     */
    public static ExtentReports createInstance() {
        String reportPath = ConfigReader.getProperty("extent.report.path");
        String reportName = ConfigReader.getProperty("extent.report.name");

        // Create directory if not exists
        File reportDir = new File(reportPath);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }

        String fullPath = reportPath + reportName;
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(fullPath);

        // Configuration
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setDocumentTitle("OrangeHRM Test Automation Report");
        sparkReporter.config().setReportName("OrangeHRM Automation Test Results");
        sparkReporter.config().setEncoding("utf-8");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);

        // System information
        extentReports.setSystemInfo("Application", "OrangeHRM");
        extentReports.setSystemInfo("Environment", "QA");
        extentReports.setSystemInfo("Browser", ConfigReader.getBrowser());
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("User", System.getProperty("user.name"));

        return extentReports;
    }

    /**
     * Get Extent Reports instance
     */
    public static ExtentReports getExtentReports() {
        if (extentReports == null) {
            createInstance();
        }
        return extentReports;
    }

    /**
     * Set current test
     */
    public static void setExtentTest(ExtentTest test) {
        extentTest.set(test);
    }

    /**
     * Get current test
     */
    public static ExtentTest getExtentTest() {
        return extentTest.get();
    }

    /**
     * Remove current test
     */
    public static void removeExtentTest() {
        extentTest.remove();
    }
}

