package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import pages.ExamSchedulePage;

public class ExamScheduleStep {

    ExamSchedulePage examSchedulePage;

    public ExamScheduleStep() {
        examSchedulePage = new ExamSchedulePage();
    }

    @Given("Imtahan cedveli buttonuna klikleyirik")
    public void examSchedule(){
        examSchedulePage.clickExamScheduleButton();
//        ExtentManager.getTest().log(Status.INFO, "Imtahan cedveli buttonuna klikleyirik");
//        examSchedulePage.switchToNewTab();
        examSchedulePage.closeNewTabAndReturn();
    }

}
