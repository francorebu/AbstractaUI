package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BuyProductTest extends BaseTest {
    boolean iconAppearing;

    @Test
    public void buyProduct() {
        gridPage.selectFirstProduct();
        productDetailsPage.clickOnAddToCart();
        alertPage.acceptAlert();
        menuPage.selectCart();
        cartPage.clickOnPlaceOrder();
        placeOrderPage.enterOrderDetails("Patrick Doe","Argentina",
                "Buenos Aires","4587452156981895","11","2030");
        iconAppearing= confirmationPage.isSucessDisplayed();
        Assert.assertTrue(iconAppearing ,"Error on final validation msg, Please check !");
    }
}
