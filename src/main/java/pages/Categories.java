package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Wait;

public class Categories {
    private WebDriver driver;
    private Wait wait;

    private By phones = By.xpath("//*[text()='Phones']");
    private By laptops = By.xpath("//*[text()='Laptops']");
    private By monitors = By.xpath("//*[text()='Monitors']");


    public Categories(WebDriver driver){
        this.driver = driver;
        this.wait = new Wait(driver);
    }

    public void clickOnPhones(){
        wait.forElementVisible(phones);
        driver.findElement(phones).click();
    }

    public void clickOnLaptops(){
        wait.forElementVisible(laptops);
        driver.findElement(laptops).click();
    }

    public void clickOnMonitors(){
        wait.forElementVisible(monitors);
        driver.findElement(monitors).click();
    }
}
