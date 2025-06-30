import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework18 extends BaseTest{
    WebElement driver = null;

    @Test
    loginbtn("akima.gordon@testpro.io");
    password("BabyboiAz1!");
    submitbtn.click();


    public void validate() throws InterruptedException{
        Assert.assertTrue(driver.findElement(By.xpath("//span[@title='Play or resume']//i")));
    }






}
