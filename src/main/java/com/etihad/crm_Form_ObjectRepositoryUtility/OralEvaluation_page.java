package com.etihad.crm_Form_ObjectRepositoryUtility;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import com.etihad.crm.generic.webdriverutility.WebDriverUtility;

public class OralEvaluation_page {

    private WebDriver driver;
    private WebDriverUtility webUtil;

    public OralEvaluation_page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        webUtil = new WebDriverUtility();
    }

    @FindBy(xpath = "//div[@id='all_tasks_group1']/div")
    private List<WebElement> lhsPlusButtons;

    @FindBy(xpath = "//div[@id='all_tasks_group2']/div")
    private List<WebElement> rhsPlusButtons;

  //  @FindBy(xpath = "//td[text()='Correct with prompting']")
  //  private WebElement correctWithPrompting;
    
   // @FindBy(xpath = "//td[text()='//td[text()='Correct']']")
   // private WebElement correctOnly;
    


    @FindBy(xpath = "//a[@id='accordion_head1']")
    private WebElement lhsOralEvaluationTitle;
    

    @FindBy(xpath = "//a[@id='accordion_head2']")
    private WebElement rhsOralEvaluationTitle;

    public void performLHSOralEvaluation() {
    	webUtil.sleep(8000);
    	for (int i = 1; i <= lhsPlusButtons.size(); i++) {
    		WebElement plus = driver.findElement(By.xpath("(//a[@data-parent='#all_tasks_group1'])[" + i + "]"));
    		webUtil.safeClick(driver, plus);
    		 WebElement correct = driver.findElement(By.xpath("(//div[@id='oralid']//td[text()='Correct with prompting'])[" + i + "]"));
    		 webUtil.safeClick(driver, correct);
    	}
    	webUtil.scrollDownToElement(driver, lhsOralEvaluationTitle);
    	webUtil.safeClick(driver, lhsOralEvaluationTitle);
    }
    

    public void performRHSOralEvaluation() {
        for (int j = 1; j <= rhsPlusButtons.size(); j++) {
            WebElement plus = driver.findElement(By.xpath("(//a[@data-parent='#all_tasks_group2'])[" + j + "]"));
            webUtil.safeClick(driver, plus);
            WebElement correctOnly = driver.findElement(By.xpath("(//div[@id='oralid']//td[text()='Correct'])[" + j + "]"));
            webUtil.safeClick(driver, correctOnly);
        }
        webUtil.scrollDownToElement(driver, rhsOralEvaluationTitle);
        webUtil.safeClick(driver, rhsOralEvaluationTitle);
    }
}
