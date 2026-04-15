package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Wait;

public class ConfirmationPage {

    private WebDriver driver;
    private Wait wait;

    private By successIcon = By.xpath("//*[@class='sa-icon sa-success animate']");
    private By okButton    = By.xpath("//*[text()='OK']");

    public ConfirmationPage(WebDriver driver){
        this.driver=driver;
        this.wait = new Wait(driver);
    }

    public boolean isSucessDisplayed(){
        this.wait.forElementVisible(okButton);
        return driver.findElement(successIcon).isDisplayed();
    }
}
