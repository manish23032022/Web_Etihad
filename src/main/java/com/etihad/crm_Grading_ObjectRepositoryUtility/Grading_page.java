package com.etihad.crm_Grading_ObjectRepositoryUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.etihad.crm.generic.webdriverutility.WebDriverUtility;

public class Grading_page {

    private WebDriver driver;
    private WebDriverUtility webUtil;
    
    public Grading_page(WebDriver driver) {
        this.driver = driver;
        this.webUtil = new WebDriverUtility();
        PageFactory.initElements(driver, this);  // <-- PageFactory initialization
    }

    @FindBy(xpath = "//span[text()='Grading Menu']")
    private WebElement gradingModule;

    @FindBy(xpath = "//li[@id='Grading_menu']//span[contains(text(),'Grading')]")
    private WebElement gradingSubModule;

    @FindBy(id = "confirmation_yes")
    private WebElement btnYes;

    // -------------------- Action Methods --------------------
    public void navigateToGradingModule() {
        webUtil.safeClick(driver, gradingModule);
    }

    public void navigateToGradingSubModule() {
        webUtil.safeClick(driver, gradingSubModule);
    }

   
    
   
    public void clickGradeButtonCurriculumWithLesson(String curriculum, String lesson) {
        WebElement gradeBtn = driver.findElement(By.xpath("//td[contains(text(),'" + curriculum + "')]" +
                "/following-sibling::td[contains(text(),'" + lesson + "')]" +
                "/following-sibling::td[@class='select_grade']"));
        webUtil.safeClick(driver, gradeBtn);
        webUtil.safeClick(driver, btnYes);
    }
    
   

    // -------------------- Getter Methods (optional) --------------------
    public WebElement getGradingModule() {
        return gradingModule;
    }

    public WebElement getGradingSubModule() {
        return gradingSubModule;
    }

    public WebElement getBtnYes() {
        return btnYes;
    }
}
