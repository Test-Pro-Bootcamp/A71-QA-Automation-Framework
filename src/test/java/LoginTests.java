import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTests extends BaseTest {
    @Test
    public void deletePlayList() throws InterruptedException{
        WebElement delete = driver.findElement(By.xpath("//section[@id='playlists']//li[@data-testid=\"playlist-context-menu-delete-105018\"]"));
        delete.click();
    }


    public void navigationToLoginPage() {

        Assert.assertEquals(driver.getCurrentUrl(), url);

    }
}