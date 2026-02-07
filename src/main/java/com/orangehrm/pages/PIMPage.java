package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * PIM (Personnel Information Management) Page Object
 * Contains all elements and actions for the PIM page
 */
public class PIMPage extends BasePage {

    // Page Elements
    @FindBy(xpath = "//h6[contains(@class,'oxd-topbar-header-breadcrumb')]//h6")
    private WebElement pimHeader;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addEmployeeButton;

    @FindBy(xpath = "//a[text()='Add Employee']")
    private WebElement addEmployeeTab;

    @FindBy(xpath = "//a[text()='Employee List']")
    private WebElement employeeListTab;

    @FindBy(xpath = "//a[text()='Reports']")
    private WebElement reportsTab;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement employeeNameSearchField;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[3]")
    private WebElement employeeIdSearchField;

    @FindBy(xpath = "//button[normalize-space()='Search']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[normalize-space()='Reset']")
    private WebElement resetButton;

    @FindBy(xpath = "//div[@class='oxd-table-card']")
    private List<WebElement> employeeRecords;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span']")
    private WebElement recordsFoundText;

    @FindBy(xpath = "//input[@name='firstName']")
    private WebElement firstNameField;

    @FindBy(xpath = "//input[@name='middleName']")
    private WebElement middleNameField;

    @FindBy(xpath = "//input[@name='lastName']")
    private WebElement lastNameField;

    @FindBy(xpath = "//button[normalize-space()='Save']")
    private WebElement saveButton;

    // Constructor
    public PIMPage(WebDriver driver) {
        super(driver);
    }

    // Page Actions

    /**
     * Check if PIM page is displayed
     */
    public boolean isPIMPageDisplayed() {
        try {
            return pimHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get PIM header text
     */
    public String getPIMHeaderText() {
        return pimHeader.getText();
    }

    /**
     * Click Add Employee button
     */
    public void clickAddEmployeeButton() {
        addEmployeeButton.click();
    }

    /**
     * Click Add Employee tab
     */
    public void clickAddEmployeeTab() {
        addEmployeeTab.click();
    }

    /**
     * Click Employee List tab
     */
    public void clickEmployeeListTab() {
        employeeListTab.click();
    }

    /**
     * Search employee by name
     */
    public void searchEmployeeByName(String name) {
        employeeNameSearchField.clear();
        employeeNameSearchField.sendKeys(name);
        searchButton.click();
    }

    /**
     * Search employee by ID
     */
    public void searchEmployeeById(String id) {
        employeeIdSearchField.clear();
        employeeIdSearchField.sendKeys(id);
        searchButton.click();
    }

    /**
     * Click reset button
     */
    public void clickResetButton() {
        resetButton.click();
    }

    /**
     * Get number of employee records
     */
    public int getEmployeeRecordsCount() {
        return employeeRecords.size();
    }

    /**
     * Check if employee records are displayed
     */
    public boolean areEmployeeRecordsDisplayed() {
        return employeeRecords.size() > 0;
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

    /**
     * Enter employee first name
     */
    public void enterFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    /**
     * Enter employee middle name
     */
    public void enterMiddleName(String middleName) {
        middleNameField.clear();
        middleNameField.sendKeys(middleName);
    }

    /**
     * Enter employee last name
     */
    public void enterLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    /**
     * Click save button
     */
    public void clickSaveButton() {
        saveButton.click();
    }
}

