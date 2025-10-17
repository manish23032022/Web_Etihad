package com.etihad.crm_Form_ObjectRepositoryUtility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EvaluationPhaseGrading_page {
private WebDriver driver;
	
	public EvaluationPhaseGrading_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	@FindBy(xpath="//a[@id='e1L' and contains(text(),'EVAL_')]")
	private WebElement lHSeVAL_1;
	

	@FindBy(xpath="//a[@id='e1L' and contains(text(),'EVAL_')]")
	private WebElement rHSeVAL_2;


	@FindBy(xpath="//input[@id='lhs_pmpf_pm']")
	private WebElement lHSpM1;
	
	@FindBy(xpath="//table[@id='task_grade_1_1_LHS']//td[@data-grade-val='4']")
	private List<WebElement> lhsGrade4List;

	@FindBy(xpath="//table[@id='task_grade_1_1_RHS']//td[@data-grade-val='4']")
	private List<WebElement> rhsGrade4List;

	public List<WebElement> getLhsGrade4List() {
	    return lhsGrade4List;
	}

	public List<WebElement> getRhsGrade4List() {
	    return rhsGrade4List;
	}
	


	

	public WebDriver getDriver() {
		return driver;
	}


	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}


	public WebElement getlHSeVAL_1() {
		return lHSeVAL_1;
	}


	public void setlHSeVAL_1(WebElement lHSeVAL_1) {
		this.lHSeVAL_1 = lHSeVAL_1;
	}


	public WebElement getrHSeVAL_2() {
		return rHSeVAL_2;
	}


	public void setrHSeVAL_2(WebElement rHSeVAL_2) {
		this.rHSeVAL_2 = rHSeVAL_2;
	}


	public WebElement getlHSpM1() {
		return lHSpM1;
	}


	public void setlHSpM1(WebElement lHSpM1) {
		this.lHSpM1 = lHSpM1;
	}


	public WebElement getlHScM1() {
		return lHScM1;
	}


	public void setlHScM1(WebElement lHScM1) {
		this.lHScM1 = lHScM1;
	}


	public List<WebElement> getlHSgrade0_5() {
		return lHSgrade0_5;
	}


	public void setlHSgrade0_5(List<WebElement> lHSgrade0_5) {
		this.lHSgrade0_5 = lHSgrade0_5;
	}


	public List<WebElement> getrHSgrade0_5() {
		return rHSgrade0_5;
	}


	public void setrHSgrade0_5(List<WebElement> rHSgrade0_5) {
		this.rHSgrade0_5 = rHSgrade0_5;
	}


	@FindBy(xpath="//input[@id='lhs_cm1_evaluation']")
	private WebElement lHScM1;
	

	@FindBy(xpath="//table[@id='task_grade_1_1_LHS']/tbody/tr/descendant::table")
	private List<WebElement> lHSgrade0_5;
	

	@FindBy(xpath="//table[@id='task_grade_1_1_RHS']/tbody/tr/descendant::table")
	private List<WebElement> rHSgrade0_5;
	
}
