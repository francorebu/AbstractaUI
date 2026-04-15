package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Wait;

public class CartPage {
    private WebDriver driver;
    private Wait wait;

    private By placeOrder = By.xpath("//button[text()='Place Order']");

    public CartPage(WebDriver driver){
        this.driver = driver;
        this.wait   = new Wait(driver);
    }

    public void clickOnPlaceOrder(){
        this.wait.forElementVisible(placeOrder);
        driver.findElement(placeOrder).click();
    }
}
