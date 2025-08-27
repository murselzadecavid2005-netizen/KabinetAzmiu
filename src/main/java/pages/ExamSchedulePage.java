package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ExamSchedulePage extends BasePage{
    public ExamSchedulePage(){

    }

    @FindBy(xpath = "//*[@id=\"main-menu\"]/li[9]/a")
    private WebElement examScheduleButton;
    public void clickExamScheduleButton(){
        waitAndClick(examScheduleButton);
    }

}
