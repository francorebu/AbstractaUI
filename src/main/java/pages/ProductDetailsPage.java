package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Wait;

public class ProductDetailsPage {
    private WebDriver driver;
    private Wait wait;

    private By addToCart = By.xpath("//*[contains(@onclick,'addToCart')]");

    public ProductDetailsPage(WebDriver driver){
        this.driver = driver;
        this.wait = new Wait(driver);
    }

    public void clickOnAddToCart(){
        wait.forElementVisible(addToCart);
        driver.findElement(addToCart).click();
    }


}
