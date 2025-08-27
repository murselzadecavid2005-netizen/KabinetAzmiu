package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MonthlyResultPage extends BasePage {

    public MonthlyResultPage(){

    }

    @FindBy(xpath = "//*[@id=\"main-menu\"]/li[10]/a")
    private WebElement monthlyResultButton;
    public void clickMonthlyResultButton(){
        waitAndClick(monthlyResultButton);
    }
}
