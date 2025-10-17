package Form_Test;

import org.testng.annotations.Test;
import com.etihad.crm.generic.basetest.BaseClass;

public class Day1_test extends BaseClass {

    @Test(groups = {"smokeTest"})
    public void end2end() throws Throwable {

        String userId = fileUtil.getDataFromPropertiesFile("becomeUserId");
       // String userId=fileUtil.getDataFromPropertiesFile("becomeUserId_01");
       // String curriculum = fileUtil.getDataFromPropertiesFile("curriculum");
      //  String lesson = fileUtil.getDataFromPropertiesFile("lesson");

       
        becomeUser.becomeUser(userId);
        grading.navigateToGradingModule();
        grading.navigateToGradingSubModule();
        grading.clickGradeButtonCurriculumWithLesson("B777 OPC SEM A OCT 21-MAR 22 LP", "DAY 1 (SEM A OCT21-MAR22)");
        oralEval.performLHSOralEvaluation();
        oralEval.performRHSOralEvaluation();

        // Step 4 - Evaluation Phase (Sample)
       // evalPhase.completeEvaluationPhase();
    }
}
