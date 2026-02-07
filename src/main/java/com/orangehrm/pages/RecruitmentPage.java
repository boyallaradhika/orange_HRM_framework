package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Recruitment Page Object
 * Contains all elements and actions for the Recruitment page
 */
public class RecruitmentPage extends BasePage {

    // Page Elements
    @FindBy(xpath = "//h6[contains(@class,'oxd-topbar-header-breadcrumb')]//h6")
    private WebElement recruitmentHeader;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addButton;

    @FindBy(xpath = "//a[text()='Candidates']")
    private WebElement candidatesTab;

    @FindBy(xpath = "//a[text()='Vacancies']")
    private WebElement vacanciesTab;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement candidateNameSearchField;

    @FindBy(xpath = "//button[normalize-space()='Search']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[normalize-space()='Reset']")
    private WebElement resetButton;

    @FindBy(xpath = "//div[@class='oxd-table-card']")
    private List<WebElement> candidateRecords;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span']")
    private WebElement recordsFoundText;

    @FindBy(xpath = "//input[@placeholder='First Name']")
    private WebElement firstNameField;

    @FindBy(xpath = "//input[@placeholder='Middle Name']")
    private WebElement middleNameField;

    @FindBy(xpath = "//input[@placeholder='Last Name']")
    private WebElement lastNameField;

    @FindBy(xpath = "//input[@placeholder='Type here']")
    private WebElement emailField;

    @FindBy(xpath = "//button[normalize-space()='Save']")
    private WebElement saveButton;

    // Constructor
    public RecruitmentPage(WebDriver driver) {
        super(driver);
    }

    // Page Actions

    /**
     * Check if Recruitment page is displayed
     */
    public boolean isRecruitmentPageDisplayed() {
        try {
            return recruitmentHeader.isDisplayed() || candidatesTab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get Recruitment header text
     */
    public String getRecruitmentHeaderText() {
        try {
            return recruitmentHeader.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Click Add button
     */
    public void clickAddButton() {
        addButton.click();
    }

    /**
     * Click Candidates tab
     */
    public void clickCandidatesTab() {
        candidatesTab.click();
    }

    /**
     * Click Vacancies tab
     */
    public void clickVacanciesTab() {
        vacanciesTab.click();
    }

    /**
     * Search candidate by name
     */
    public void searchCandidateByName(String name) {
        candidateNameSearchField.clear();
        candidateNameSearchField.sendKeys(name);
        searchButton.click();
    }

    /**
     * Click reset button
     */
    public void clickResetButton() {
        resetButton.click();
    }

    /**
     * Get number of candidate records
     */
    public int getCandidateRecordsCount() {
        return candidateRecords.size();
    }

    /**
     * Check if candidate records are displayed
     */
    public boolean areCandidateRecordsDisplayed() {
        return candidateRecords.size() > 0;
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

