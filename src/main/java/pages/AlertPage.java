package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.Wait;

public class AlertPage {

    private WebDriver driver;
    private Wait wait;

    public AlertPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new Wait(driver);
    }

    public void acceptAlert() {
        wait.waitForAlert().accept();
    }

}
