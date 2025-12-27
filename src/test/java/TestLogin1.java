import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginFacade;
import pages.LoginPage;
import pages.UserHomePage;

import java.time.Duration;

public class TestLogin1 extends TestBase {

    LoginPage loginPage;
    String userName,password;
    LoginFacade loginFacade;

    @Test(priority = 0)
    public void setup1(){
        System.out.println("Starting login");
        loginPage = new LoginPage(driver);
        loginFacade = new LoginFacade(driver);
        String webUrl = properties.getProperty("launchUrl");
        userName = properties.getProperty("username");
        password = properties.getProperty("password");
        driver.get(webUrl);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    @Test(priority = 1)
    public void checkLogin() throws InterruptedException {
        Assert.assertTrue(loginFacade.loginAndCheckLoggedIn(userName,password));
    }
}
