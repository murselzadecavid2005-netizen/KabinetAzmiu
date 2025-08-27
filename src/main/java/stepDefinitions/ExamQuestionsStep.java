package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.DriverManager;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.ExamQuestionsPage;

public class ExamQuestionsStep {

    public ExamQuestionsPage examQuestionsPage;
    public DriverManager driverManager;
    public ExamQuestionsStep(){
        examQuestionsPage = new ExamQuestionsPage();

    }

    @Given("Esas sehifeye geri donus edirik")
    public void given(){
      examQuestionsPage.clickHomePage();
//        ExtentManager.getTest().log(Status.INFO, "Esas sehifeye geri donus edirik");

    }

    @When("Imtahan suallari buttonuna klikleyirik")
    public void examQuestionsWhen(){
        examQuestionsPage.clickExamQuestionsButton();
//        ExtentManager.getTest().log(Status.INFO, "Imtahan suallari buttonuna klikleyirik");

    }


}
