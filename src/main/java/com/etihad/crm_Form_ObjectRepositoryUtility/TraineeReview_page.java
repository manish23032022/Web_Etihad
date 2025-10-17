package com.etihad.crm_Form_ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TraineeReview_page {
private WebDriver driver;
	
	public TraineeReview_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(xpath="//button[text()='Trainee Acknowledgement']")
	private WebElement traineeAcknowledgementBtn;
	

	public WebElement getTraineeAcknowledgementBtn() throws InterruptedException {
		Thread.sleep(1000);
		return traineeAcknowledgementBtn;
	}

	public void setTraineeAcknowledgementBtn(WebElement traineeAcknowledgementBtn) {
		this.traineeAcknowledgementBtn = traineeAcknowledgementBtn;
	}

	@FindBy(xpath="//button[text()='Trainee Acknowledgement']")
	private WebElement submitBtn;
	

	public WebElement getSubmitBtn() throws InterruptedException {
		Thread.sleep(1000);
		return submitBtn;
	}

	public void setSubmitBtn(WebElement submitBtn) {
		this.submitBtn = submitBtn;
	}
}
