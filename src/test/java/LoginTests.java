import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pom.HomePage;
import pom.LoginPage;

import java.time.Duration;

public class LoginTests extends BaseTest {
    public void loginValidEmailPassword() {


        @Test
        public void loginValidEmailPassword(){
            LoginPage loginPage = new LoginPage(driver);
            HomePage homePage = new HomePage(driver);

            loginPage.provideEamil("Akima.gordon@testpro.io");
            loginPage.providePassword("BabyboiAz1!");
            loginPage.clickSubmit();


                Assert.assertTrue(avatarIcon.isDisplayed());
            }


        }
    }