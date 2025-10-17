package com.etihad.crm_Record_ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecordsAdmin_page {

	public RecordsAdmin_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//span[text()='Records']")
	private WebElement recordMod;
	
//	@FindBy(xpath="//span[contains(text(),'Records Admin')]")
//	private WebElement recordsAdminSubMod;
	
	@FindBy(xpath="//li[@id='Records_Admin_submenu']/a/span[contains(text(),'Admin')]")
	private WebElement recordsAdminSubMod;

public WebElement getRecordMod() {
	return recordMod;
}

public void setRecordMod(WebElement recordModule) {
	this.recordMod = recordModule;
}

public WebElement getRecordsAdminSubMod() {
	return recordsAdminSubMod;
}

public void setRecordsAdminSubMod(WebElement recordsAdmin) {
	this.recordsAdminSubMod = recordsAdmin;
}
	


}
