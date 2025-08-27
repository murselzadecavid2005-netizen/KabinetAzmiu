package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
    public LoginPage() {

    }


    @FindBy(xpath = "//input[@name='username']")
    public WebElement emailButton;
    public void clickEmailButton(String email) {
        waitAndClick(emailButton);
        emailButton.sendKeys(email);
    }

    @FindBy(xpath = "//input[@name='password']")
    public WebElement passwordButton;
    public void clickPasswordButton(String password) {
        passwordButton.sendKeys(password);
    }

    @FindBy(xpath = "//button[@name='giris']")
    public WebElement loginButton;
    public void clickLoginButton() {
        loginButton.click();
    }


}
