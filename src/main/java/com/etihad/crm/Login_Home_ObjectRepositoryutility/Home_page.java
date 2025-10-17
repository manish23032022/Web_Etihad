package com.etihad.crm.Login_Home_ObjectRepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.etihad.crm.generic.webdriverutility.WebDriverUtility;

/**
 * Home Page POM
 * Contains elements & actions for Home Page navigation and logout
 * Uses WebDriverUtility for safe actions
 * 
 * @author Manish
 */
public class Home_page {

    private WebDriver driver;
    private WebDriverUtility webUtil;

    public Home_page(WebDriver driver) {
        this.driver = driver;
        this.webUtil = new WebDriverUtility();
        PageFactory.initElements(driver, this);
    }

    /** -------------------- Logout Elements -------------------- */
    @FindBy(xpath = "//span[@class='avatar avatar-online']")
    private WebElement imgLogout;

    @FindBy(xpath = "//a[text()=' Logout']")
    private WebElement logoutBtn;

    /** -------------------- Navigation Menu Elements -------------------- */
    @FindBy(xpath = "//span[text()='AIMS Scheduling']")
    private WebElement aimSchedulingMod;

    @FindBy(xpath = "//span[text()='Records']")
    private WebElement recordMod;

    @FindBy(xpath = "//span[text()='Grading Menu']")
    private WebElement gradingMod;

    @FindBy(xpath = "//span[text()='Curriculum ']")
    private WebElement curriculumMod;

    @FindBy(xpath = "//span[text()='Devices']")
    private WebElement devicesMod;

    @FindBy(xpath = "//span[text()='Self Service Data Review ']")
    private WebElement selfServiceDataReviewMod;

    @FindBy(xpath = "//li[@id='Settings_Menu']/a/span[contains(text(),'Settings')]")
    private WebElement settingsMod;

    @FindBy(xpath = "//span[text()='Assigned Courses']")
    private WebElement assignCourseMod;

    @FindBy(xpath = "//span[text()='Security']")
    private WebElement securityMod;

    @FindBy(xpath = "//span[text()='Reports']")
    private WebElement reportsMod;

    /** -------------------- Dashboard Elements -------------------- */
    @FindBy(xpath = "//div[text()='RECORDS']")
    private WebElement recordDashboard;

    @FindBy(xpath = "//div[text()='DEVICES']")
    private WebElement devicesDashboard;

    @FindBy(xpath = "//div[text()='CURRICULUM']")
    private WebElement curriculumDashboard;

    @FindBy(xpath = "//div[text()='GRADING']")
    private WebElement gradingDashboard;

    @FindBy(xpath = "//div[text()='SETTINGS']")
    private WebElement settingsDashboard;

    @FindBy(xpath = "//div[text()='SECURITY']")
    private WebElement securityDashboard;

    @FindBy(xpath = "//div[text()='REPORTS']")
    private WebElement reportsDashboard;

    /** -------------------- Business Methods -------------------- */

    /** Logout from the application */
    public void logout() {
        webUtil.safeClick(driver, imgLogout);
        webUtil.safeClick(driver, logoutBtn);
        System.out.println("=== Logout successful ===");
    }

    /** Navigation Methods */
    public void navigateToRecords() {
        webUtil.safeClick(driver, recordMod);
    }

    public void navigateToGrading() {
        webUtil.safeClick(driver, gradingMod);
    }

    public void navigateToCurriculum() {
        webUtil.safeClick(driver, curriculumMod);
    }

    public void navigateToDevices() {
        webUtil.safeClick(driver, devicesMod);
    }

    public void navigateToSettings() {
        webUtil.safeClick(driver, settingsMod);
    }

    public void navigateToReports() {
        webUtil.safeClick(driver, reportsMod);
    }

    public void navigateToAimsScheduling() {
        webUtil.safeClick(driver, aimSchedulingMod);
    }

    public void navigateToSelfServiceDataReview() {
        webUtil.safeClick(driver, selfServiceDataReviewMod);
    }

    public void navigateToAssignCourses() {
        webUtil.safeClick(driver, assignCourseMod);
    }

   
	
	

	public void navigateToSecurity() {
        webUtil.safeClick(driver, securityMod);
    }

    /** -------------------- Getter Methods for Dashboards (optional) -------------------- */
    public WebElement getRecordDashboard() { 
    	return recordDashboard; 
    }
    
    
    public WebElement getDevicesDashboard() { 
    	return devicesDashboard; 
    }
    
    
    public WebElement getCurriculumDashboard() {
    	return curriculumDashboard; 
    }
    
    
    public WebElement getGradingDashboard() { 
    	return gradingDashboard; 
    }
    
    
    public WebElement getSettingsDashboard() { 
    	return settingsDashboard; 
    }
    
    
    public WebElement getSecurityDashboard() { 
    	return securityDashboard; 
    }
    
    
    public WebElement getReportsDashboard() { 
    	return reportsDashboard; 
    }
    
    public WebElement getAimSchedulingMod() {
		return aimSchedulingMod;
	}


	public WebElement getAssignCourseMod() {
		return assignCourseMod;
	}
	
	public WebElement getSelfServiceDataReviewMod() {
			return selfServiceDataReviewMod;
	}

		

    
    
}
