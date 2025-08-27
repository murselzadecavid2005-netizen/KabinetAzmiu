package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.DriverManager;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.LessonTablePage;

public class LessonTableStep {
    public LessonTablePage lessonTablePage;

    public LessonTableStep(){
        lessonTablePage = new LessonTablePage();
    }

    @Given("Esas sehifeye daxil oluruq")
    public void homePage1(){
       lessonTablePage.clickHomePage();
//        ExtentManager.getTest().log(Status.INFO, "Esas sehifeye daxil oluruq");
    }

    @When("Ders cedveli buttonuna click edirik")
    public void lessonTable(){
        lessonTablePage.clickLessonTableButton();
//        ExtentManager.getTest().log(Status.INFO, "Ders cedveli buttonuna click edirik");
    }
}
