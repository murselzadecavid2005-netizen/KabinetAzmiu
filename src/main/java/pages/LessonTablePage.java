package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LessonTablePage extends BasePage{
    public LessonTablePage(){

    }

    @FindBy(xpath = "//a[normalize-space()='Əsas səhifə']")
    public WebElement homePage;
    public void clickHomePage(){
        waitAndClick(homePage);
    }

    @FindBy(xpath = "//a[contains(text(),'Dərs cədvəli')]")
    public WebElement lessonTableButton;
    public void clickLessonTableButton(){
        lessonTableButton.click();
    }
}
