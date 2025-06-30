import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class BaseTest {
    public WebDriver driver = null;
    public String url = null;
    @BeforeSuite
    static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    @Parameters({"BaseURL"})
    public void initiateBrowser(String baseURL){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        url = baseURL;

    }

    @BeforeTest
    public void getUrl(){
        String url = null;
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    public void navitgateToPage(){
        driver.get(url);
    }

    public void provideEmail(String email){
        WebElement emailField = driver.findElement(By.cssSelector("input[type='email']"));
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void providePassword(String password){
        WebElement passwordField = driver.findElement(By.cssSelector("input[type='password']"));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void submitbtn() throws InterruptedException{
        WebElement submitbtn = driver.findElement(By.cssSelector("button[type='submit']"));
        submitbtn.click();
        Thread.sleep(2000);
    }

    public void playList() throws InterruptedException{
        WebElement playList = driver.findElement(By.cssSelector("a[href='#!/playlist/105018']"));
        playList.click();
        Thread.sleep(2000);
    }

    public void playsong() throws InterruptedException{
        WebElement playsong = driver.findElement(By.xpath("//section[@id='playlistWrapper']//td[@class='title']"));
        playsong.click();
        playsong.click();
        Thread.sleep(2000);
    }

    public void isAvatarDisplayed() {
        WebElement avatarIcon = driver.findElement(By.cssSelector("img[alt='Avatar of student']");
        Assert.assertTrue(avatarIcon.isDisplayed());
    }

    public void clickSubmit() {
        WebElement submit = driver.findElement(By.cssSelector("button[type='submit']"));
    }
    @DataProvider(name="IncorrectLoginData")
    public Object[][] negativeTestData(){
        return new Object[][]{
                {"invalid@testpro.io","invalidPassword"},
                {"wrongemail@testpro.io","wrongPassword"},
                {"invalid@testpro.io","BabyboiAz1"},
                {"","BabyboiAz1!"},
                {"",""}
        };
    }
}