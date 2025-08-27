package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FinalScorePage extends BasePage{
    public FinalScorePage(){

    }
    @FindBy(xpath = "//*[@id=\"main-menu\"]/li[11]/a")
    private WebElement finalScoreButton;
    public void clickFinalScoreButton(){
        waitAndClick(finalScoreButton);
    }
}
