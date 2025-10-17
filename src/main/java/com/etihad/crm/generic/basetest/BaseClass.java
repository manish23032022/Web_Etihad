package com.etihad.crm.generic.basetest;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.*;

import com.etihad.crm.Login_Home_ObjectRepositoryutility.*;
import com.etihad.crm.generic.databaseutlity.DataBaseUtility;
import com.etihad.crm.generic.fileutility.FileUtility;
import com.etihad.crm.generic.webdriverutility.WebDriverUtility;
import com.etihad.crm_Form_ObjectRepositoryUtility.OralEvaluation_page;
import com.etihad.crm_Grading_ObjectRepositoryUtility.CabinCrewiPerform_page;
import com.etihad.crm_Grading_ObjectRepositoryUtility.GradingCabinCrew_page;
import com.etihad.crm_Grading_ObjectRepositoryUtility.Grading_page;
import com.etihad.crm_Record_ObjectRepositoryUtility.BecomeUser_page;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public DataBaseUtility dbUtil = new DataBaseUtility();
    public FileUtility fileUtil = new FileUtility();
    public WebDriverUtility webUtil = new WebDriverUtility();
    public WebDriver driver;
    public static WebDriver sdriver;

    public BecomeUser_page becomeUser;
    public Grading_page grading;
    public OralEvaluation_page oralEval;
    public Login_page login;
    public CabinCrewiPerform_page cabinCrewiPerform; 
    public GradingCabinCrew_page gradingCabinCrew;

    /** -------------------- BEFORE SUITE -------------------- */
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        try {
            String dbUrl = fileUtil.getDataFromPropertiesFile("url");
            String dbUser = fileUtil.getDataFromPropertiesFile("username");
            String dbPass = fileUtil.getDataFromPropertiesFile("password");

            if(dbUrl != null && !dbUrl.isEmpty()) {
                dbUtil.getDbConnection(dbUrl, dbUser, dbPass);
            } else {
                System.out.println("=== DB details missing, skipping DB connection ===");
            }
        } catch (Exception e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
    }

    /** -------------------- BEFORE CLASS -------------------- */
    @BeforeClass(alwaysRun = true)
    public void beforeClass() throws Throwable {
        // Get browser from system property or config file
        String browser = System.getProperty("browser", fileUtil.getDataFromPropertiesFile("browser"));
        
        if (browser == null || browser.isEmpty()) {
            System.out.println("Browser not specified. Launching Chrome by default.");
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(new ChromeOptions());
        } 
        else if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(new ChromeOptions());
            System.out.println("Launching Chrome browser");
        } 
        else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver(new FirefoxOptions());
            System.out.println("Launching Firefox browser");
        } 
        else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver(new EdgeOptions());
            System.out.println("Launching Edge browser");
        } 
        else {
            System.out.println("Unrecognized browser: " + browser + ". Launching Chrome by default.");
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(new ChromeOptions());
        }

        driver.manage().window().maximize();
        webUtil.waitForPageToLoad(driver);
        sdriver = driver;

        System.out.println("=== Browser launched successfully ===");
    }


    /** -------------------- BEFORE METHOD -------------------- */
    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() throws Throwable {
        String url = System.getProperty("url", fileUtil.getDataFromPropertiesFile("url"));
        String username = System.getProperty("username", fileUtil.getDataFromPropertiesFile("username"));
        String password = System.getProperty("password", fileUtil.getDataFromPropertiesFile("password"));

        login = new Login_page(driver);
        login.loginToapp(url, username, password);

        // Initialize POM pages
        becomeUser = new BecomeUser_page(driver);
        grading = new Grading_page(driver);
        oralEval = new OralEvaluation_page(driver);
        cabinCrewiPerform = new CabinCrewiPerform_page(driver);
        gradingCabinCrew = new GradingCabinCrew_page(driver);
    }

    /** -------------------- AFTER METHOD -------------------- */
    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        try {
            new Home_page(driver).logout();
        } catch (Exception e) {
            System.out.println("Logout failed or already logged out.");
        }
    }

    /** -------------------- AFTER CLASS -------------------- */
    @AfterClass(alwaysRun = true)
    public void afterClass() {
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("=== Browser closed ===");
            } catch (Exception e) {
                System.out.println("Error quitting driver: " + e.getMessage());
            }
        }
    }

    /** -------------------- AFTER SUITE -------------------- */
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        try {
            dbUtil.closeDbConnection();
            System.out.println("=== Database disconnected ===");
        } catch (Exception e) {
            System.out.println("Error closing DB connection: " + e.getMessage());
        }
    }
}
