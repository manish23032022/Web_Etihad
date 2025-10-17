package com.etihad.crm_Grading_ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CabinCrewiPerform_page {
	
	public CabinCrewiPerform_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Grading Menu']")
	private WebElement gradingMod;
	

	@FindBy(xpath="//li[@id='Grading_menu']/a/span[contains(text(),'Grading')]")
	private WebElement cabinCrewiPerformSubMod;

	public WebElement getGradingMod() {
	return gradingMod;
	}

	public void setGradingMod(WebElement GradingModule) {
	this.gradingMod = GradingModule;
	}
	
	public WebElement getCabinCrewiPerformSubMod() {
		return cabinCrewiPerformSubMod;
		}

	public void setCabinCrewiPerformSubMod(WebElement CabinCrewiPerformSubModule) {
		this.cabinCrewiPerformSubMod = CabinCrewiPerformSubModule;
		}

}
