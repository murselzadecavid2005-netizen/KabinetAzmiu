package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ElectronicMagazinePage extends BasePage{

    public ElectronicMagazinePage(){

    }

    @FindBy(xpath = "//a[normalize-space()='Əsas səhifə']")
    public WebElement homePage;
    public void clickHomePage(){
        waitAndClick(homePage);
    }

    @FindBy(xpath = "//a[contains(text(), 'Elektron jurnal')]")
    public WebElement electronicMagazineButton;
    public void clickElectronicMagazineButton(){
        electronicMagazineButton.click();
    }

}
