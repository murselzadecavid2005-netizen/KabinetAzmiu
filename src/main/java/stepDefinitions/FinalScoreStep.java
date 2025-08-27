package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.DriverManager;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import pages.FinalScorePage;

public class FinalScoreStep {

    DriverManager driverManager;
    public FinalScorePage finalScorePage;
    public FinalScoreStep(){
        finalScorePage = new FinalScorePage();
    }

    @Given("Yekun bal buttonuna klikleyirik")
    public void finalScore(){
        finalScorePage.clickFinalScoreButton();
//        ExtentManager.getTest().log(Status.INFO, "Yekun bal buttonuna klikleyirik");
        driverManager.quitDriver();
    }

}
