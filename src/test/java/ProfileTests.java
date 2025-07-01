import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ProfileTests extends BaseTest{

    @Test
    public void changeProfileName() throws InterruptedException{

        provideEmail("akima.gordon@testpro.io");
        providePassword("BabyboiAz1!");
        clickSubmit();

        clickAvatarIcon();

        String randomName = generateRandomName();

        provideCurrenttPassword("BabyboiAz1!");
        provideProfileName(randomName);
        clickSaveButton();

        WebElement actualProfileName = driver.findElement(By.cssSelector("2.view-profile>span"));
        Assert.assertEquals(actualProfileName.getText(), randomName);

    }
}
