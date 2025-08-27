package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.MaterialsPage;

public class MaterialsStep {

    public MaterialsPage materialsPage;

    public MaterialsStep(){
        materialsPage = new MaterialsPage();
    }

    @Given("Esas sehifeye geri donuruk")
    public void homePage4(){
        materialsPage.clickHomePage();
//        ExtentManager.getTest().log(Status.INFO, "Esas sehifeye geri donuruk");

    }

    @When("Elektron materiallar buttonuna klikleyirik")
    public void materials(){
        materialsPage.clickMaterialsButton();
//        ExtentManager.getTest().log(Status.INFO, "Elektron materiallar buttonuna klikleyirik");

    }

}
