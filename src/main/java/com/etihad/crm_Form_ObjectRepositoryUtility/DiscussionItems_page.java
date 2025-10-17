package com.etihad.crm_Form_ObjectRepositoryUtility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DiscussionItems_page {
private WebDriver driver;
	
	public DiscussionItems_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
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
	
	@FindBy(xpath="//label[text()='Yes']")
	private List<WebElement> yesBtn;
	
	public List<WebElement> getYesBtn() throws InterruptedException {
		Thread.sleep(2000);
	return yesBtn;
	}

	public void setYesBtn(List<WebElement> yesBtn) {
	this.yesBtn = yesBtn;
	}

}
