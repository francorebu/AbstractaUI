package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Wait;

public class LoginPage {

    private WebDriver driver;
    private Wait wait;

    private By username    = By.id("loginusername");
    private By password    = By.id("loginpassword");
    private By logInButton = By.xpath("//*[@onclick='logIn()']");
    private By close       = By.xpath("//*[@id='logInModal']//*[text()='Close']");

    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.wait   = new Wait(driver);
    }

    public void loginUser(String user,String pass){
        enterUserName(user);
        enterPassword(pass);
        clickOnLoginButton();
    }

    public void enterUserName(String value){
        this.wait.forElementVisible(logInButton);
        driver.findElement(username).sendKeys(value);
    }

    public void enterPassword(String value){
        driver.findElement(password).sendKeys(value);
    }
    public void clickOnLoginButton(){
        driver.findElement(logInButton).click();
    }

    public void clickOnClose(){
        this.wait.forElementVisible(close);
        driver.findElement(close).click();
    }

}
