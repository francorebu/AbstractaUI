package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Wait;

public class PaginationPage {

    private WebDriver driver;
    private Wait wait;

    private By next = By.id("next2");
    private By prev = By.xpath("//*[@id='prev2']");


    public PaginationPage(WebDriver driver){
        this.driver=driver;
        this.wait = new Wait(driver);
    }

    public void clickOnNext(){
        driver.findElement(next).click();
        wait.forElementNotVisible(next);
    }


}
