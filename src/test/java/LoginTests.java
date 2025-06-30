import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    @Test (enabled = true, priority = 0, description = "login with invalid email and valid password")
    public void loginInvalidemailValidPassword(){

        provideEmail("Inavlid@testpro.io");
        providePassword("BabyboiAz1!");
//    public void navigationToLoginPage() {

        Assert.assertEquals(driver.getCurrentUrl(), url);

        @Test (enabled = true, priority = 1, description = "Login with valid email and valid password")
        public void loginValidEmailPassword(){

            provideEmail("akima.gordon@testpro.io");
            providePassword("BabyboiAz1!");
            clickSubmit();
            isAvatarDisplayed();
        }
    }
    @Test(dataProvider = "IncorrectLoginData")
    public void NegativeTesting(String email, String password) throws InterruptedException{
        provideEmail(email);
        providePassword(password);
        clickSubmit();
        Thread.sleep(2000);

        Assert.assertEquals(driver.getCurrentUrl(),url);
    }

}