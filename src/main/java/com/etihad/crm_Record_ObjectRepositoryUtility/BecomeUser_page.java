package com.etihad.crm_Record_ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;
import com.etihad.crm.generic.webdriverutility.WebDriverUtility;

public class BecomeUser_page {

    private WebDriver driver;
    private WebDriverUtility webUtil;

    public BecomeUser_page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        webUtil = new WebDriverUtility();
    }

    @FindBy(xpath = "//span[text()='Records']")
    private WebElement recordModule;

    @FindBy(xpath = "//li[@id='superUser_menu']//span[contains(text(),'Become')]")
    private WebElement becomeUserSubModule;

    @FindBy(id = "usernameField")
    private WebElement userInput;

    @FindBy(xpath = "//button[text()='Become User']")
    private WebElement btnBecomeUser;

    public void becomeUser(String userId) {
        webUtil.safeClick(driver, recordModule);
        webUtil.safeClick(driver, becomeUserSubModule);
        webUtil.safeType(driver, userInput, userId);
        webUtil.safeClick(driver, btnBecomeUser);
        webUtil.sleep(2000);
    }
}
