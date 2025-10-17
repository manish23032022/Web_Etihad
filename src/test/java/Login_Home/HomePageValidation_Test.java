package Login_Home;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.etihad.crm.Login_Home_ObjectRepositoryutility.Home_page;
import com.etihad.crm.generic.basetest.BaseClass;



public class HomePageValidation_Test extends BaseClass{
	
	@Test(groups = {"smokeTest"})
	public void validateHomePageModules() {
		Home_page home = new Home_page(driver);

	    Assert.assertTrue(home.getCurriculumDashboard().isDisplayed(), "Curriculum module not displayed in sidebar");
	    Assert.assertTrue(home.getRecordDashboard().isDisplayed(), "Record module not displayed in sidebar");
	    Assert.assertTrue(home.getGradingDashboard().isDisplayed(), "Grading module not displayed in sidebar");
	    Assert.assertTrue(home.getAimSchedulingMod().isDisplayed(), "Aim Scheduling module not displayed in sidebar");
	    Assert.assertTrue(home.getDevicesDashboard().isDisplayed(), "Devices module not displayed in sidebar");
	    Assert.assertTrue(home.getSelfServiceDataReviewMod().isDisplayed(), "Self Services Data Review module not displayed in sidebar");

	    Assert.assertTrue(home.getSettingsDashboard().isDisplayed(), "Setting module not displayed in sidebar");


	    Assert.assertTrue(home.getAssignCourseMod().isDisplayed(), "Assign Courses module not displayed in sidebar");
	    Assert.assertTrue(home.getSecurityDashboard().isDisplayed(), "Security module not displayed in sidebar");
	    
	    
}}
