package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * My Info Page Object
 * Contains all elements and actions for the My Info page
 */
public class MyInfoPage extends BasePage {

    // Page Elements
    @FindBy(xpath = "//h6[text()='PIM']")
    private WebElement pimHeader;

    @FindBy(xpath = "//input[@name='firstName']")
    private WebElement firstNameField;

    @FindBy(xpath = "//input[@name='middleName']")
    private WebElement middleNameField;

    @FindBy(xpath = "//input[@name='lastName']")
    private WebElement lastNameField;

    @FindBy(xpath = "//input[@placeholder='Employee Id']")
    private WebElement employeeIdField;

    @FindBy(xpath = "//label[text()='Nickname']/../..//input")
    private WebElement nicknameField;

    @FindBy(xpath = "//a[text()='Contact Details']")
    private WebElement contactDetailsTab;

    @FindBy(xpath = "//a[text()='Emergency Contacts']")
    private WebElement emergencyContactsTab;

    @FindBy(xpath = "//a[text()='Dependents']")
    private WebElement dependentsTab;

    @FindBy(xpath = "//a[text()='Immigration']")
    private WebElement immigrationTab;

    @FindBy(xpath = "//a[text()='Job']")
    private WebElement jobTab;

    @FindBy(xpath = "//a[text()='Salary']")
    private WebElement salaryTab;

    @FindBy(xpath = "//a[text()='Report-to']")
    private WebElement reportToTab;

    @FindBy(xpath = "//a[text()='Qualifications']")
    private WebElement qualificationsTab;

    @FindBy(xpath = "(//button[normalize-space()='Save'])[1]")
    private WebElement saveButton;

    @FindBy(xpath = "//p[contains(@class,'oxd-text--toast-message')]")
    private WebElement toastMessage;

    // Constructor
    public MyInfoPage(WebDriver driver) {
        super(driver);
    }

    // Page Actions

    /**
     * Check if My Info page is displayed
     */
    public boolean isMyInfoPageDisplayed() {
        try {
            return firstNameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get first name
     */
    public String getFirstName() {
        return firstNameField.getAttribute("value");
    }

    /**
     * Get middle name
     */
    public String getMiddleName() {
        return middleNameField.getAttribute("value");
    }

    /**
     * Get last name
     */
    public String getLastName() {
        return lastNameField.getAttribute("value");
    }

    /**
     * Get employee ID
     */
    public String getEmployeeId() {
        return employeeIdField.getAttribute("value");
    }

    /**
     * Update first name
     */
    public void updateFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    /**
     * Update middle name
     */
    public void updateMiddleName(String middleName) {
        middleNameField.clear();
        middleNameField.sendKeys(middleName);
    }

    /**
     * Update last name
     */
    public void updateLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    /**
     * Click save button
     */
    public void clickSaveButton() {
        saveButton.click();
    }

    /**
     * Click Contact Details tab
     */
    public void clickContactDetailsTab() {
        contactDetailsTab.click();
    }

    /**
     * Click Emergency Contacts tab
     */
    public void clickEmergencyContactsTab() {
        emergencyContactsTab.click();
    }

    /**
     * Click Dependents tab
     */
    public void clickDependentsTab() {
        dependentsTab.click();
    }

    /**
     * Click Job tab
     */
    public void clickJobTab() {
        jobTab.click();
    }

    /**
     * Click Salary tab
     */
    public void clickSalaryTab() {
        salaryTab.click();
    }

    /**
     * Click Qualifications tab
     */
    public void clickQualificationsTab() {
        qualificationsTab.click();
    }

    /**
     * Get toast message text
     */
    public String getToastMessage() {
        try {
            return toastMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if toast message is displayed
     */
    public boolean isToastMessageDisplayed() {
        try {
            return toastMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

