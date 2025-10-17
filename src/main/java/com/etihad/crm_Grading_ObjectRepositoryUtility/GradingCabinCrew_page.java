package com.etihad.crm_Grading_ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GradingCabinCrew_page {
	
	public GradingCabinCrew_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Grading Menu']")
	private WebElement gradingMod;
	

	@FindBy(xpath="//li[@id='GradingCC_menu']/a/span[contains(text(),'Grading Cabin Crew')]")
	private WebElement gradingCabinCrewSubMod;

	public WebElement getGradingMod() {
	return gradingMod;
	}

	public void setGradingMod(WebElement GradingModule) {
	this.gradingMod = GradingModule;
	}
	
	public WebElement getGradingCabinCrewSubMod() {
		return gradingCabinCrewSubMod;
		}

	public void setGradingCabinCrewSubMod(WebElement GradingCabinCrewSubModule) {
		this.gradingCabinCrewSubMod = GradingCabinCrewSubModule;
		}

}
