package data;
import org.testng.annotations.DataProvider;
public class LoginData {
    @DataProvider(name = "loginData")
    public Object[][] loginTestData() {
        return new Object[][] {
                {"THIRU", "THIRU@2005", true},
                {"wronguser", "wrongpass", false}
        };
    }
}
