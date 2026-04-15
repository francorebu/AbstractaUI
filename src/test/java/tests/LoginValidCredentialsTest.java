package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginValidCredentialsTest extends BaseTest{

    @Test
    public void logValidCredentials() throws InterruptedException {
        menuPage.selectLogIn();
        loginPage.loginUser("patrickdoe","12345678");
        Assert.assertTrue(menuPage.isUserLogguedIn(),"User is not loggued in , Please check !");
    }
}
