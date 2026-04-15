package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;

public class BaseTest {

    protected WebDriver driver;
    protected String TESTING_PAGE_URL = "https://www.demoblaze.com/";
    protected PaginationPage paginationPage;
    protected GridPage gridPage;
    protected Categories categories;
    protected ProductDetailsPage productDetailsPage;
    protected AlertPage alertPage;
    protected MenuPage menuPage;
    protected CartPage cartPage;
    protected PlaceOrderPage placeOrderPage;
    protected ConfirmationPage confirmationPage;
    protected LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        initializeDriver();
        navigateToTestingPage();
        initializePages();
    }

    public void initializeDriver() {
        ChromeOptions chromeOptions = new ChromeOptions();
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
    }

    public void navigateToTestingPage() {
        driver.get(TESTING_PAGE_URL);
    }

    public void initializePages() {
        paginationPage     = new PaginationPage(driver);
        gridPage           = new GridPage(driver);
        categories         = new Categories(driver);
        productDetailsPage = new ProductDetailsPage(driver);
        alertPage          = new AlertPage(driver);
        menuPage           = new MenuPage(driver);
        cartPage           = new CartPage(driver);
        placeOrderPage     = new PlaceOrderPage(driver);
        confirmationPage   = new ConfirmationPage(driver);
        loginPage          = new LoginPage(driver);

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
