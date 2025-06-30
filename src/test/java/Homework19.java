import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework19 extends BaseTest {


    public void deletePlayList() throws InterruptedException{
        provideEmail("Inavlid@testpro.io");
        providePassword("BabyboiAz1!");
        clickSubmit();

        WebElement delete = driver.findElement(By.cssSelector("button[title='Delete this playlist']"));
        delete.click();

        Assert.assertEquals("Deleted playlist Test");
    }

}
