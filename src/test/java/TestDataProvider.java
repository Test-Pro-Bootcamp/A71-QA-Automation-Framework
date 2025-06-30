import org.testng.annotations.DataProvider;

public class TestDataProvider extends BaseTest{
    @DataProvider(name="IncorrectLoginData")
    public static Object[][] negativeTestData(){
        return new Object[][]{
                {"invalid@testpro.io","invalidPassword"},
                {"wrongemail@testpro.io","wrongPassword"},
                {"invalid@testpro.io","BabyboiAz1"},
                {"","BabyboiAz1!"},
                {"",""}
        };
    }
}
