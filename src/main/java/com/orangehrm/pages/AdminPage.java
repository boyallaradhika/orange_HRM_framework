package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Admin Page Object
 * Contains all elements and actions for the Admin page
 */
public class AdminPage extends BasePage {

    // Page Elements
    @FindBy(xpath = "//h6[contains(@class,'oxd-topbar-header-breadcrumb')]//h6")
    private WebElement adminHeader;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addButton;

    @FindBy(xpath = "//div[@class='oxd-table-card']")
    private List<WebElement> userRecords;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement usernameSearchField;

    @FindBy(xpath = "//button[normalize-space()='Search']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[normalize-space()='Reset']")
    private WebElement resetButton;

    @FindBy(xpath = "//span[text()='User Management ']")
    private WebElement userManagementMenu;

    @FindBy(xpath = "//a[text()='Users']")
    private WebElement usersSubMenu;

    @FindBy(xpath = "//span[text()='Job ']")
    private WebElement jobMenu;

    @FindBy(xpath = "//span[text()='Organization ']")
    private WebElement organizationMenu;

    @FindBy(xpath = "//span[text()='Qualifications ']")
    private WebElement qualificationsMenu;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span']")
    private WebElement recordsFoundText;

    // Constructor
    public AdminPage(WebDriver driver) {
        super(driver);
    }

    // Page Actions

    /**
     * Check if Admin page is displayed
     */
    public boolean isAdminPageDisplayed() {
        try {
            return adminHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get admin header text
     */
    public String getAdminHeaderText() {
        return adminHeader.getText();
    }

    /**
     * Click Add button
     */
    public void clickAddButton() {
        addButton.click();
    }

    /**
     * Search user by username
     */
    public void searchUserByUsername(String username) {
        usernameSearchField.clear();
        usernameSearchField.sendKeys(username);
        searchButton.click();
    }

    /**
     * Click reset button
     */
    public void clickResetButton() {
        resetButton.click();
    }

    /**
     * Get number of user records displayed
     */
    public int getUserRecordsCount() {
        return userRecords.size();
    }

    /**
     * Check if records are displayed
     */
    public boolean areRecordsDisplayed() {
        return userRecords.size() > 0;
    }

    /**
     * Navigate to User Management
     */
    public void navigateToUserManagement() {
        userManagementMenu.click();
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

