package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CurriculumPage extends BasePage {
    public CurriculumPage() {

    }


    @FindBy(xpath = "//a[normalize-space()='Əsas səhifə']")
    public WebElement homePage;
    public void clickHomePage(){
        waitAndClick(homePage);
    }

    @FindBy(xpath = "//a[contains(text(),'Tədris planı')]")
    private WebElement curriculumButton;
    public void clickCurriculumButton(){
        curriculumButton.click();
    }
}
