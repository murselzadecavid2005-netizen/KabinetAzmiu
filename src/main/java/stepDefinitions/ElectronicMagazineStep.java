package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.ElectronicMagazinePage;

public class ElectronicMagazineStep {
    public ElectronicMagazinePage electronicMagazinePage;
    public ElectronicMagazineStep(){
        electronicMagazinePage = new ElectronicMagazinePage();
    }

    @Given("Esas sehifeye klikleyirik")
    public void homePage3(){
        electronicMagazinePage.clickHomePage();
//        ExtentManager.getTest().log(Status.INFO, "Esas sehifeye klikleyirik");

    }

    @When("Elektron jurnal buttonuna klikleyirik")
    public void electronicMagazine(){
        electronicMagazinePage.clickElectronicMagazineButton();
//        ExtentManager.getTest().log(Status.INFO, "Elektron jurnal buttonuna klikleyirik");

    }



}
