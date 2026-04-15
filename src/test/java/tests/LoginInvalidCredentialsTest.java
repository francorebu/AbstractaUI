package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginInvalidCredentialsTest extends BaseTest{

    @Test
    public void logInValidCredentials() throws InterruptedException {
        menuPage.selectLogIn();
        loginPage.loginUser("patrickdoe","invalidPass");
        alertPage.acceptAlert();
        loginPage.clickOnClose();
        Assert.assertFalse(menuPage.isUserLogguedIn(),"User is loggued in , Please check !");
    }
}
