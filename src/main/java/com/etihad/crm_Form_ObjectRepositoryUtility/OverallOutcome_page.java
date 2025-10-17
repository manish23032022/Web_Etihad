package com.etihad.crm_Form_ObjectRepositoryUtility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OverallOutcome_page {
private WebDriver driver;
	
	public OverallOutcome_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(xpath="//table[@id='overall_COM_GRD_LHS']//td[@data-grade-val='4']")
	private List<WebElement> overallGrade4List;
	
	public List<WebElement> getOverallGrade4List() throws InterruptedException {
		Thread.sleep(2000);
	return overallGrade4List;
	}

	public void setOverallGrade4List(List<WebElement> overallGrade4List) {
	this.overallGrade4List = overallGrade4List;
	}
	
	@FindBy(xpath="//label[text()='Competent']")
	private WebElement competentBtn;
	

	public WebElement getCompetentBtn() throws InterruptedException {
		Thread.sleep(2000);
		return competentBtn;
	}

	public void setCompetentBtn(WebElement competentBtn) {
		this.competentBtn = competentBtn;
	}
	
	@FindBy(xpath="//textarea[@id='overallcomment_textarea_LHS']")
	private WebElement additionalComment;
	

	public WebElement getAdditionalComment() throws InterruptedException {
		Thread.sleep(2000);
		return additionalComment;
	}

	public void setAdditionalComment(WebElement additionalComment) {
		this.additionalComment = additionalComment;
	}
	
	@FindBy(xpath="//button[text()='Save and next']")
	private WebElement saveAndNextBtn;
	

	public WebElement getSaveAndNextBtn() {
		return saveAndNextBtn;
	}

	public void setSaveAndNextBtn(WebElement saveAndNextBtn) {
		this.saveAndNextBtn = saveAndNextBtn;
	}

}
