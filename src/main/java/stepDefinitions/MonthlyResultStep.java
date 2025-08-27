package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import pages.MaterialsPage;
import pages.MonthlyResultPage;

public class MonthlyResultStep {

    public MonthlyResultPage monthlyResultPage;
    public MonthlyResultStep(){
        monthlyResultPage = new MonthlyResultPage();
    }

    @Given("Ayliq neticeler buttonuna klikleyirik")
    public void monthlyResult(){
        monthlyResultPage.clickMonthlyResultButton();
//        ExtentManager.getTest().log(Status.INFO, "Ayliq neticeler buttonuna klikleyirik");

    }


}
