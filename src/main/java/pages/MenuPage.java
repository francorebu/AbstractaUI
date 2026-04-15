package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Wait;

public class MenuPage {

    private WebDriver driver;
    private Wait wait;

    private By cart  = By.id("cartur");
    private By logIn = By.id("login2");
    private By welcome= By.id("nameofuser");

    public MenuPage(WebDriver driver){
        this.driver = driver;
        this.wait   = new Wait(driver);
    }

    public void selectCart(){
        this.wait.forElementVisible(cart);
        driver.findElement(cart).click();
    }

    public void selectLogIn(){
        this.wait.forElementVisible(logIn);
        driver.findElement(logIn).click();
    }

    public boolean isUserLogguedIn(){
        try{
            this.wait.forElementVisible(welcome);
            driver.findElement(welcome).isDisplayed();
            return true;
        }
        catch(Exception e){
            return false;
            }
        }
    }

