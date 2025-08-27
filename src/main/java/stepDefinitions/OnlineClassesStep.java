package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.OnlineClassesPage;

public class OnlineClassesStep {
    public OnlineClassesPage onlineClassesPage;
    public OnlineClassesStep(){
        onlineClassesPage = new OnlineClassesPage();
    }

    @Given("Esas sehifeye qayidiriq")
    public void homePage(){
        onlineClassesPage.clickHomPageButton();
//        ExtentManager.getTest().log(Status.INFO, "Esas sehifeye qayidiriq");

    }

    @When("Onlayn dersler buttonuna klikleyirik")
    public void onlineClasses(){
        onlineClassesPage.clickClassesButton();
//        ExtentManager.getTest().log(Status.INFO, "Onlayn dersler buttonuna klikleyirik");

    }


}
