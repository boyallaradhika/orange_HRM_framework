package com.orangehrm.base;

import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base Test Class
 * Parent class for all test classes
 */
public class BaseTest {

    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setup() {
        logger.info("Setting up the test environment");
        driver = DriverFactory.initializeDriver();
        driver.get(ConfigReader.getUrl());
        logger.info("Navigated to URL: " + ConfigReader.getUrl());
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down the test environment");
        if (driver != null) {
            DriverFactory.quitDriver();
            logger.info("Browser closed successfully");
        }
    }
}

