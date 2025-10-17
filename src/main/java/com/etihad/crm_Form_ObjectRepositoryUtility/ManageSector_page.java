package com.etihad.crm_Form_ObjectRepositoryUtility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageSector_page {
private WebDriver driver;
	
	public ManageSector_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(xpath="//select[@id='Lfus_Sectors']")
	private WebElement numberOfSelectorLFUS;
	
	public WebElement getNumberOfSelectorLFUS() throws InterruptedException {
		Thread.sleep(2000);
	return numberOfSelectorLFUS;
	}

	public void setNumberOfSelectorLFUS(WebElement NumberOfSelector) {
	this.numberOfSelectorLFUS = NumberOfSelector;
	}
	
	@FindBy(xpath="//select[@id='Approach_list_1']")
	private WebElement appType1;
	
	public WebElement getAppType1() throws InterruptedException {
		Thread.sleep(2000);
	return appType1;
	}

	public void setappType1(WebElement AppType1) {
	this.appType1 = AppType1;
	}
	
	@FindBy(xpath="//select[@id='Approach_list_2']")
	private WebElement appType2;
	
	public WebElement getAppType2() throws InterruptedException {
		Thread.sleep(2000);
	return appType2;
	}

	public void setappType2(WebElement AppType2) {
	this.appType2 = AppType2;
	}

	@FindBy(xpath="//tbody[@id='sectorsBody']/tr[2]/td[5]/label[text()='PM']")
	private WebElement pm;
	
	public WebElement getPm() throws InterruptedException {
		Thread.sleep(2000);
	return pm;
	}

	public void setPm(WebElement Pm) {
	this.pm = Pm;
	}
	
	@FindBy(xpath="//tbody[@id='sectorsBody']/tr[1]/td[6]/label[contains(text(),'PF')]")
	private WebElement pf;
	
	public WebElement getPf() throws InterruptedException {
		Thread.sleep(2000);
	return pf;
	}

	public void setPf(WebElement Pf) {
	this.pf = Pf;
	}
	
	@FindBy(xpath="//button[text()='Next']")
	private WebElement nextBtn;
	
	public WebElement getNextBtn() throws InterruptedException {
		Thread.sleep(2000);
		return nextBtn;
	}

	public void setNextBtn(WebElement nextBtn) {
	this.nextBtn = nextBtn;
	}

}
