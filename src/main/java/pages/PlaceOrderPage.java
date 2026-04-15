package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Wait;

public class PlaceOrderPage {
    private WebDriver driver;
    private Wait wait;

    private By name     = By.xpath("//*[@id='name']");
    private By country  = By.xpath("//*[@id='country']");
    private By city     = By.xpath("//*[@id='city']");
    private By card     = By.xpath("//*[@id='card']");
    private By month     = By.xpath("//*[@id='month']");
    private By year     = By.xpath("//*[@id='year']");
    private By purchase = By.xpath("//*[text()='Purchase']");

    public PlaceOrderPage(WebDriver driver){
        this.driver=driver;
        this.wait = new Wait(driver);
    }

    public void enterOrderDetails(String name,String country,String city,String card,String month,String year){
        this.enterName(name);
        this.enterCountry(country);
        this.enterCity(city);
        this.enterCard(card);
        this.enterMonth(month);
        this.enterYear(year);
        this.clickOnPurchase();
    }

    public void enterName(String value){
        wait.forElementVisible(name);
        driver.findElement(name).sendKeys(value);
    }

    public void enterCountry(String value){
        driver.findElement(country).sendKeys(value);
    }

    public void enterCity(String value){
        driver.findElement(city).sendKeys(value);
    }

    public void enterCard(String value){
        driver.findElement(card).sendKeys(value);
    }

    public void enterMonth(String value){
        driver.findElement(month).sendKeys(value);
    }

    public void enterYear(String value){
        driver.findElement(name).sendKeys(value);
    }

    public void clickOnPurchase(){
        driver.findElement(purchase).click();
    }
}
