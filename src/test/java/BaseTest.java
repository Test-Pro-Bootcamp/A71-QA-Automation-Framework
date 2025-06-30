import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import java.time.Duration;

public class BaseTest {
    public WebDriver driver = null;

    @BeforeSuite
    static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void initiateBrowser(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

    }

    @BeforeTest
    public void getUrl(){
        String url = "https://qa.koel.app/";
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    public void loginbtn(String email){
        WebElement loginbtn = driver.findElement(By.cssSelector("input[type='email']"));
        loginbtn.click();
        loginbtn.sendKeys();
    }

    public void password(String password){
       WebElement password = driver.findElement(By.cssSelector("input[type='password']"));
       password.click();
       password.sendKeys();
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
}