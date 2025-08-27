package stepDefinitions;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginStep {
    public LoginPage loginPage;

    public LoginStep() {
         loginPage = new LoginPage();
    }

    @Given("The user navigates to the homepage")
    public void homePage(){
        String link = "https://kabinet.azmiu.edu.az/istifadechi/giris";
        loginPage.driver.get(link);
        loginPage.driver.manage().window().maximize();
//        ExtentManager.getTest().log(Status.INFO, "The user navigates to the homepage");

    }

    @And("The user enters email {string}")
    public void clickEmail(String email) {
        loginPage.clickEmailButton(email);
//        ExtentManager.getTest().log(Status.INFO, "The user enters email {string}");

    }

    @When("The user enters password {string}")
    public void clickPassword(String password) {
        loginPage.clickPasswordButton(password);
//        ExtentManager.getTest().log(Status.INFO, "The user enters password {string}");

    }

    @Then("Clicks on the Daxil ol button and proceeds to the homepage")
    public void clickLogin(){
        loginPage.clickLoginButton();
//        ExtentManager.getTest().log(Status.INFO, "Clicks on the Daxil ol button and proceeds to the homepage");

    }
}