package com.etihad.crm.Login_Home_ObjectRepositoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.etihad.crm.generic.webdriverutility.WebDriverUtility;

/**
 * 
 * @author Manish
 * 
 * Contains Login page elements & business lib like login()
 *
 */  
public class Login_page extends WebDriverUtility{                              // Rule-1  create a separte java class
                           
	WebDriver driver;
	 public Login_page(WebDriver driver) {             //Rule 3 : Object Initialization
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	 }
	 
	 @FindBy(xpath="//a[contains(text(), 'here to Login')]")                        // Rule-2 Object Creation
		private WebElement clickHereLogin; 
	                           
	@FindBy(name="userName")                        // Rule-2 Object Creation
	private WebElement usernameEdt;
	
	@FindBy(name="password")
	private WebElement passwordEdt;
	
	@FindBy(xpath="//input[@type='submit']")
	private WebElement loginBtn;
	     
	
	public WebElement getClickHereLogin() {            //Rule-4 : Object Encapsulation
		return clickHereLogin;                        //Rule-5 : Object Utilization
	} 
	
	public void setClickHereLogin(WebElement clickHereToLogin) {
		this.clickHereLogin = clickHereToLogin;
		}
	
	public WebElement getUsernameEdt() {            //Rule-4 : Object Encapsulation
		return usernameEdt;                        //Rule-5 : Object Utilization
	}
	
	public void setUsernameEdt(WebElement username) {
		this.usernameEdt = username;
		}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}
	
	public void setPasswordEdt(WebElement password) {
		this.passwordEdt = password;
		}
	

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	public void setLoginBtn(WebElement loginBtn) {
		this.loginBtn = loginBtn;
	}
	
/**
 *  login to application based username , password , url argumnets 
 * @param url
 * @param username
 * @param password
 */
	 public void loginToapp(String url , String username , String password) {
		 waitForPageToLoad(driver);
		// clickHereLogin.click();
		 driver.get(url);	
		 usernameEdt.sendKeys(username);
		 passwordEdt.sendKeys(password);
		 loginBtn.click();
	 }
	
	
}
