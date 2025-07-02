package pom;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;


public class HomePage extends BasePage {
    public HomePage(WebDriver givenDriver){
        super(givenDriver);
    }
    By userAvatartIcon = By.cssSelector("img.avatar");
    public WebElement getUserAvatar (){
        return findElement(userAvatartIcon);
    }
}
