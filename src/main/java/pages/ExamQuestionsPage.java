package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ExamQuestionsPage extends BasePage {
    public ExamQuestionsPage(){

    }

    @FindBy(xpath = "//a[normalize-space()='Əsas səhifə']")
    public WebElement homePage;
    public void clickHomePage(){
        waitAndClick(homePage);
    }

    @FindBy(xpath = "//a[@target='_examSystem' and contains(text(), 'İmtahan sualları')]")
    public WebElement examQuestionsButton;
    public void clickExamQuestionsButton(){
        examQuestionsButton.click();
    }
//a[contains(text(), 'İmtahan sualları')]

}
