package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Wait;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GridPage {

    private WebDriver driver;
    private Wait wait;

    private By firstProduct = By.xpath("(//*[@id='tbodyid']//img)[1]");
    private By titles = By.xpath("//*[@class='hrefch']");
    private By prices = By.xpath("//*[@id='tbodyid']//h5");
    private By grid = By.id("tbodyid");

    public GridPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new Wait(driver);
    }

    public void waitForGridToLoad() {
        wait.forElementVisible(grid);
    }

    public void selectFirstProduct(){
        wait.forElementVisible(firstProduct);
        driver.findElement(firstProduct).click();
    }

    public List<String> getTitles() {
        waitForGridToLoad();
        List<String> titleList = new ArrayList<>();
        for (WebElement element : driver.findElements(titles)) {
            titleList.add(element.getText());
        }
        return titleList;
    }

    public List<String> getPrices() {
        waitForGridToLoad();
        List<String> priceList = new ArrayList<>();
        for (WebElement element : driver.findElements(prices)) {
            priceList.add(element.getText());
        }
        return priceList;
    }

    public List<String> getLinks() {
        waitForGridToLoad();
        List<String> linkList = new ArrayList<>();
        for (WebElement element : driver.findElements(titles)) {
            linkList.add(element.getAttribute("href"));
        }
        return linkList;
    }

    public List<Map<String, String>> getGridData() {
        waitForGridToLoad();

        List<String> titles = getTitles();
        List<String> prices = getPrices();
        List<String> links = getLinks();

        List<Map<String, String>> gridData = new ArrayList<>();

        for (int i = 0; i < titles.size(); i++) {
            Map<String, String> product = new HashMap<>();
            product.put("title", titles.get(i));
            product.put("price", prices.get(i));
            product.put("link", links.get(i));
            gridData.add(product);
        }

        return gridData;
    }

    public void displayData() {
        List<Map<String, String>> gridData = getGridData();

        for (Map<String, String> product : gridData) {
            System.out.println("Title : " + product.get("title"));
            System.out.println("Price : " + product.get("price"));
            System.out.println("Link  : " + product.get("link"));
            System.out.println("-----------------------------------");
        }
    }

}

