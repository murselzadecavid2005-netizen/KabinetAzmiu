package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MaterialsPage extends BasePage{
    public MaterialsPage(){

    }
    @FindBy(xpath = "//a[normalize-space()='Əsas səhifə']")
    public WebElement homePage;
    public void clickHomePage(){
        waitAndClick(homePage);
    }

    @FindBy(xpath = "//a[contains(text(), 'Elektron materiallar')]")
    public WebElement materialsButton;
    public void clickMaterialsButton(){
        materialsButton.click();
    }
}
