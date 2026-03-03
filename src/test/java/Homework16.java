import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import java.time.Duration;

public class Homework16 {

    public void registrationNavigation() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //navigate to "https://qa.koel.app/"
        String url = "https://qa.koel.app/";
        driver.get(url);

        // Click the Registration link
        WebElement submit = driver.findElement(By.cssSelector("input[type='registration']"));
        submit.click();

        //Verify that you are redirected to Registration page using Assert method
        Assert.assertEquals(driver.getCurrentUrl();
        

    }
