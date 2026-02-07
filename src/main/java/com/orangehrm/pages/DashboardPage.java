package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Dashboard Page Object
 * Contains all elements and actions for the Dashboard page
 */
public class DashboardPage extends BasePage {

    // Page Elements
    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    private WebElement userDropdown;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutLink;

    @FindBy(xpath = "//span[contains(@class,'oxd-main-menu-item')]")
    private List<WebElement> menuItems;

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//span[text()='Time']")
    private WebElement timeMenu;

    @FindBy(xpath = "//span[text()='Recruitment']")
    private WebElement recruitmentMenu;

    @FindBy(xpath = "//span[text()='My Info']")
    private WebElement myInfoMenu;

    @FindBy(xpath = "//span[text()='Performance']")
    private WebElement performanceMenu;

    @FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
    private WebElement loggedInUserName;

    // Constructor
    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // Page Actions

    /**
     * Check if dashboard is displayed
     */
    public boolean isDashboardDisplayed() {
        try {
            return dashboardHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get dashboard header text
     */
    public String getDashboardHeaderText() {
        return dashboardHeader.getText();
    }

    /**
     * Get logged in user name
     */
    public String getLoggedInUserName() {
        return loggedInUserName.getText();
    }

    /**
     * Click on user dropdown
     */
    public DashboardPage clickUserDropdown() {
        userDropdown.click();
        return this;
    }

    /**
     * Logout from application
     */
    public LoginPage logout() {
        clickUserDropdown();
        logoutLink.click();
        return new LoginPage(driver);
    }

    /**
     * Navigate to Admin menu
     */
    public AdminPage navigateToAdmin() {
        adminMenu.click();
        return new AdminPage(driver);
    }

    /**
     * Navigate to PIM menu
     */
    public PIMPage navigateToPIM() {
        pimMenu.click();
        return new PIMPage(driver);
    }

    /**
     * Navigate to Leave menu
     */
    public LeavePage navigateToLeave() {
        leaveMenu.click();
        return new LeavePage(driver);
    }

    /**
     * Navigate to Time menu
     */
    public void navigateToTime() {
        timeMenu.click();
    }

    /**
     * Navigate to Recruitment menu
     */
    public RecruitmentPage navigateToRecruitment() {
        recruitmentMenu.click();
        return new RecruitmentPage(driver);
    }

    /**
     * Navigate to My Info menu
     */
    public MyInfoPage navigateToMyInfo() {
        myInfoMenu.click();
        return new MyInfoPage(driver);
    }

    /**
     * Get number of menu items
     */
    public int getMenuItemsCount() {
        return menuItems.size();
    }
}

