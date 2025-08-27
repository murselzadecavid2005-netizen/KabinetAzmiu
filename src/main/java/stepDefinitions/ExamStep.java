package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.DriverManager;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ExamPage;

public class ExamStep {
    public ExamPage examPage;
    public ExamStep(){
        examPage = new ExamPage();
    }

    @Given("Yeni pencere acilir")
    public void newGiven(){
       examPage.clickHomePage();
//       ExtentManager.getTest().log(Status.INFO, "Yeni pencere acilir");

    }

    @When("Imtahan cedveli bolmesine daxil oluruq")
    public void exam(){
        examPage.clickExamButton();
        examPage.switchToNewTab();
//        ExtentManager.getTest().log(Status.INFO, "Imtahan cedveli bolmesine daxil oluruq");
    }

    @Then("Vaxti kecmis buttonuna click edirik")
    public void timeOutButton(){
        examPage.clickTimeOutButton();
        examPage.switchToNewTab();
//        ExtentManager.getTest().log(Status.INFO, "Vaxti kecmis buttonuna click edirik");

    }
    @And("Novbeti 6 ay buttonuna click edirik")
    public void sixMonthLaterButton(){
        examPage.switchToNewTab();
        examPage.clickSixMonthLaterButton();
//        ExtentManager.getTest().log(Status.INFO, "Novbeti 6 ay buttonuna click edirik");

    }
//
    @And("Kurslar uzre cesidlemeye click edirik")
    public void sortTimeLine(){
        examPage.switchToNewTab();
        examPage.clickSortTimeLineButton();
//        ExtentManager.getTest().log(Status.INFO, "Kurslar uzre cesidlemeye click edirik");

    }
//
    @And("Tarixlere gore cesidlemeye click edirik")
    public void sortByDate(){
        examPage.clickSortByDatesButton();
        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "Tarixlere gore cesidlemeye click edirik");

    }
//
    @And("{string} buttonuna click edirik")
    public void search(String axtaris){
        examPage.clickSearchButton(axtaris);
        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "{string} buttonuna click edirik");

    }
//
    @And("Butun kurslar buttonuna click edirik")
    public void course(){
        examPage.clickCourseButton();
        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "Butun kurslar buttonuna click edirik");

    }

    @And("Analoq ve reqem emali buttonuna click ederik")
    public void analogAndDigital(){
        examPage.clickAnalogAndDigitalButton();
        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "Analoq ve reqem emali buttonuna click ederik");

    }
//
    @And("Menim kurslarim bolmesine click edirik")
    public void myCourse(){
        examPage.clickMyCourseButton();
        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "Menim kurslarim bolmesine click edirik");

    }

    @And("Hamisi bolmesine daxil oluruq")
    public void groupingDropdown(){
        examPage.clickGroupingDropdownButton();
        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "Hamisi bolmesine daxil oluruq");

    }
//
    @And("Davam eden buttonuna click edirik")
    public void inprogress(){
        examPage.clickInprogressButton();
        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "Davam eden buttonuna click edirik");

    }

    @And("Sonra {string} buttonuna click edirik")
    public void search2(String axtaris2){
        examPage.clickGetSearchButton(axtaris2);
        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "Sonra {string} buttonuna click edirik");

    }

    @And("SortBy yazisina click edirik")
    public void sortBy(){
        examPage.clickSortByButton();
//        examPage.switchToNewTab();

//        ExtentManager.getTest().log(Status.INFO, "SortBy yazisina click edirik");

    }
//
    @And("LastAccessed butonuna click edirik")
    public void lastAccessed(){
        examPage.clickLastAccessedButton();
//        examPage.switchToNewTab();
//        ExtentManager.getTest().log(Status.INFO, "LastAccessed butonuna click edirik");

    }

    @And("Kart buttonuna click edirik")
    public void card(){
        examPage.clickCardButton();
//        examPage.switchToNewTab();
//        ExtentManager.getTest().log(Status.INFO, "Kart buttonuna click edirik");

    }

    @And("Summary bolmesine click edirik")
    public void summary(){
        examPage.clickSummaryButton();

        examPage.closeNewTabAndReturn();
    }











}
