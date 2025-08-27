package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.CurriculumPage;

public class CurriculumStep {

    public CurriculumPage curriculumPage;

    public  CurriculumStep() {
        curriculumPage = new CurriculumPage();

    }

    @Given("Esas sehifeye kecid edirik")
    public void homePage2(){
        curriculumPage.clickHomePage();
//        ExtentManager.getTest().log(Status.INFO, "Esas sehifeye kecid edirik");
    }

    @When("Tedris plani buttonuna click edirik")
    public void curriculum(){
        curriculumPage.clickCurriculumButton();
//        ExtentManager.getTest().log(Status.INFO, "Tedris plani buttonuna click edirik");

    }
}
