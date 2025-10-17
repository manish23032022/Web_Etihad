package com.etihad.crm_Form_ObjectRepositoryUtility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Maneuvers_page {
private WebDriver driver;
	
	public Maneuvers_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	@FindBy(xpath="//a[@href='#open_maneuvers_all_tasks_LHS' and contains(.,'MANEUVERS TRAINING GRADING')]")
	private WebElement lHS_Maneuvers;
	

	@FindBy(xpath="//a[@href='#open_maneuvers_all_tasks_RHS' and contains(.,'MANEUVERS TRAINING GRADING')]")
	private WebElement rHS_Maneuvers;
	

	public WebDriver getDriver() {
		return driver;
	}


	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}


	public WebElement getlHS_Maneuvers() {
		return lHS_Maneuvers;
	}


	public void setlHS_Maneuvers(WebElement lHS_Maneuvers) {
		this.lHS_Maneuvers = lHS_Maneuvers;
	}


	public WebElement getrHS_Maneuvers() {
		return rHS_Maneuvers;
	}


	public void setrHS_Maneuvers(WebElement rHS_Maneuvers) {
		this.rHS_Maneuvers = rHS_Maneuvers;
	}


	public List<WebElement> getlHS_AllPlusIcon() {
		return lHS_AllPlusIcon;
	}


	public void setlHS_AllPlusIcon(List<WebElement> lHS_AllPlusIcon) {
		this.lHS_AllPlusIcon = lHS_AllPlusIcon;
	}


	public List<WebElement> getrHS_AllPlusIcon() {
		return rHS_AllPlusIcon;
	}


	public void setrHS_AllPlusIcon(List<WebElement> rHS_AllPlusIcon) {
		this.rHS_AllPlusIcon = rHS_AllPlusIcon;
	}


	public List<WebElement> getLhsGrade4List() {
		return lhsGrade4List;
	}


	public void setLhsGrade4List(List<WebElement> lhsGrade4List) {
		this.lhsGrade4List = lhsGrade4List;
	}


	public List<WebElement> getRhsGrade4List() {
		return rhsGrade4List;
	}


	public void setRhsGrade4List(List<WebElement> rhsGrade4List) {
		this.rhsGrade4List = rhsGrade4List;
	}


	@FindBy(xpath="//div[@id='all_tasks_group_LHS']/div[@class='panel panel-default']")
	private List<WebElement> lHS_AllPlusIcon;
	

	@FindBy(xpath="//div[@id='all_tasks_group_LHS']/div[@class='panel panel-default']")
	private List<WebElement> rHS_AllPlusIcon;
	

	@FindBy(xpath="//table[@id='grading_part_204_269_324_T_LHS']//td[@data-grade-val='4']")
	private List<WebElement> lhsGrade4List;


	@FindBy(xpath="//table[@id='grading_part_204_270_324_T_RHS']//td[@data-grade-val='4']")
	private List<WebElement> rhsGrade4List;
}
