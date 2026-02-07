package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Leave Page Object
 * Contains all elements and actions for the Leave page
 */
public class LeavePage extends BasePage {

    // Page Elements
    @FindBy(xpath = "//h6[contains(@class,'oxd-topbar-header-breadcrumb')]//h6")
    private WebElement leaveHeader;

    @FindBy(xpath = "//a[text()='Apply']")
    private WebElement applyTab;

    @FindBy(xpath = "//a[text()='My Leave']")
    private WebElement myLeaveTab;

    @FindBy(xpath = "//a[text()='Entitlements ']")
    private WebElement entitlementsTab;

    @FindBy(xpath = "//a[text()='Reports']")
    private WebElement reportsTab;

    @FindBy(xpath = "//a[text()='Configure ']")
    private WebElement configureTab;

    @FindBy(xpath = "//a[text()='Leave List']")
    private WebElement leaveListTab;

    @FindBy(xpath = "//a[text()='Assign Leave']")
    private WebElement assignLeaveTab;

    @FindBy(xpath = "//div[@class='oxd-table-card']")
    private List<WebElement> leaveRecords;

    @FindBy(xpath = "//button[normalize-space()='Search']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[normalize-space()='Reset']")
    private WebElement resetButton;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span']")
    private WebElement recordsFoundText;

    @FindBy(xpath = "//p[contains(@class,'oxd-userdropdown-name')]")
    private WebElement userDropdownName;

    // Constructor
    public LeavePage(WebDriver driver) {
        super(driver);
    }

    // Page Actions

    /**
     * Check if Leave page is displayed
     */
    public boolean isLeavePageDisplayed() {
        try {
            return leaveHeader.isDisplayed() || applyTab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get Leave header text
     */
    public String getLeaveHeaderText() {
        try {
            return leaveHeader.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Click Apply tab
     */
    public void clickApplyTab() {
        applyTab.click();
    }

    /**
     * Click My Leave tab
     */
    public void clickMyLeaveTab() {
        myLeaveTab.click();
    }

    /**
     * Click Entitlements tab
     */
    public void clickEntitlementsTab() {
        entitlementsTab.click();
    }

    /**
     * Click Reports tab
     */
    public void clickReportsTab() {
        reportsTab.click();
    }

    /**
     * Click Configure tab
     */
    public void clickConfigureTab() {
        configureTab.click();
    }

    /**
     * Click Leave List tab
     */
    public void clickLeaveListTab() {
        leaveListTab.click();
    }

    /**
     * Click Assign Leave tab
     */
    public void clickAssignLeaveTab() {
        assignLeaveTab.click();
    }

    /**
     * Get number of leave records
     */
    public int getLeaveRecordsCount() {
        return leaveRecords.size();
    }

    /**
     * Click search button
     */
    public void clickSearchButton() {
        searchButton.click();
    }

    /**
     * Click reset button
     */
    public void clickResetButton() {
        resetButton.click();
    }

    /**
     * Get records found text
     */
    public String getRecordsFoundText() {
        try {
            return recordsFoundText.getText();
        } catch (Exception e) {
            return "";
        }
    }
}

