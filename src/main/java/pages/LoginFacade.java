package pages;

import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LoginFacade {

    private WebDriver driver;
    private LoginPage loginPage;
    private UserHomePage userHomePage;

    public LoginFacade(WebDriver driver){
        this.driver = driver;
        loginPage = new LoginPage(driver);
        userHomePage = new UserHomePage(driver);
    }

    public boolean loginAndCheckLoggedIn(String userName, String password) throws InterruptedException {
        loginPage.enterUserName(userName);
        loginPage.enterUserPassword(password);
        loginPage.clickSubmitButton();
        Thread.sleep(Duration.ofSeconds(10));
        try{
            return userHomePage.checkIfLoggedInTitleIsThere();
        }
        catch (Exception ex){
            return false;
        }
    }
}
