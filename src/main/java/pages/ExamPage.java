package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ExamPage extends BasePage{
    public ExamPage(){

    }

    @FindBy(xpath = "//a[normalize-space()='Əsas səhifə']")
    private WebElement homePage;
    public void clickHomePage(){
        waitAndClick(homePage);
    }
    @FindBy(xpath = "//a[normalize-space()='İmtahan sualları']")
    public WebElement examButton;
    public  void clickExamButton(){
        waitAndClick(examButton);
    }

    @FindBy(xpath = "//button[@title='Filter timeline by date']")
    private WebElement timeOutButton;
    public void clickTimeOutButton(){
        waitAndClick(timeOutButton);
    }

    @FindBy(xpath = "//a[normalize-space()='Növbəti 6 ay']")
    private WebElement sixMonthLaterButton;
    public void clickSixMonthLaterButton(){
        waitAndClick(sixMonthLaterButton);
    }

    @FindBy(xpath = "//button[@title='Sort timeline items']")
    private WebElement sortTimeLineButton;
    public void clickSortTimeLineButton(){
        waitAndClick(sortTimeLineButton);
    }

    @FindBy(xpath = "//a[@data-filtername='sortbydates']")
    private WebElement sortByDatesButton;
    public void clickSortByDatesButton(){
        waitAndClick(sortByDatesButton);
    }

    @FindBy(xpath = "//input[@name='search']")
    private WebElement searchButton;
    public void clickSearchButton(String axtaris){
        waitAndClick(searchButton);
        searchButton.sendKeys(axtaris);
    }

    @FindBy(xpath = "//select[@name='course']")
    private WebElement courseButton;
    public void clickCourseButton(){
        waitAndClick(courseButton);
    }

    @FindBy(xpath = "//option[@value='253']")
    private WebElement analogAndDigitalButton;
    public void clickAnalogAndDigitalButton(){
        waitAndClick(analogAndDigitalButton);
    }

    @FindBy(xpath = "//a[normalize-space()='Mənim kurslarım']")
    private WebElement myCourseButton;
    public void clickMyCourseButton(){
        waitAndClick(myCourseButton);
    }

    @FindBy(xpath = "//button[@id='groupingdropdown']")
    private WebElement groupingDropdownButton;
    public void clickGroupingDropdownButton(){
        waitAndClick(groupingDropdownButton);
    }

    @FindBy(xpath = "//a[@data-value='inprogress']")
    private WebElement inprogressButton;
    public void clickInprogressButton(){
        waitAndClick(inprogressButton);
    }

    @FindBy(xpath = "//input[@placeholder='Axtar']")
    private WebElement getSearchButton;
    public void clickGetSearchButton(String axtaris2){
        waitAndClick(getSearchButton);
        getSearchButton.sendKeys(axtaris2);
    }

    @FindBy(xpath = "//button[@id='sortingdropdown']")
    private WebElement sortByButton;
    public void clickSortByButton(){
        waitAndClick(sortByButton);
    }

    @FindBy(xpath = "//a[@data-pref='lastaccessed']")
    private WebElement lastAccessedButton;
    public void clickLastAccessedButton(){
        waitAndClick(lastAccessedButton);
    }

    @FindBy(xpath = "//button[@id='displaydropdown']")
    private WebElement cardButton;
    public void clickCardButton(){
        waitAndClick(cardButton);
    }

    @FindBy(xpath = "//a[@data-pref='summary']")
    private WebElement summaryButton;
    public void clickSummaryButton(){
        waitAndClick(summaryButton);
    }










}
