import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTests extends BaseTest {
    public void loginValidEmailPassword() {


        @Test(enabled = true, priority = 3, description = "Login with valid email and empty password")
        public void loginValidEmailEmptyPassword () throws InterruptedExceptioon {

            navigateToPage();
            provideEmail("demo@testpro.io");
            providePassword("");
            clickSubmit();

            Assert.assertEquals(driver.getCurrentUrl(), url);
            public void isAvatarDisplayed () {
                WebElement avatarIcon = driver.findElement(By.cssSelector("img[class='avatar']"));
                Assert.assertTrue(avatarIcon.isDisplayed());
            }


        }
    }
}