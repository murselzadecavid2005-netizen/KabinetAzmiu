package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OnlineClassesPage extends  BasePage{
    public OnlineClassesPage(){

    }

    @FindBy(xpath = "//a[normalize-space()='Əsas səhifə']")
    private WebElement homPage;
    public void clickHomPageButton() {
        waitAndClick(homPage);
    }

    @FindBy(xpath = "//*[@id=\"main-menu\"]/li[8]/a")
    private WebElement classesButton;
    public void clickClassesButton() {
        waitAndClick(classesButton);
    }

}

