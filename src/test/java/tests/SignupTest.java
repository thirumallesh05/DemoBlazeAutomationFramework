package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignupPage;
import utils.TestDataGenerator;
public class SignupTest extends BaseTest {
    @Test
    public void verifySuccessfulSignup() {
        SignupPage signupPage = new SignupPage(driver);
        signupPage.clickSignup();
        String username =
                TestDataGenerator.generateUsername();
        signupPage.signup(username, "Test@123");
        String alertText = signupPage.getAlertText();
        System.out.println(alertText);
        Assert.assertEquals(alertText,
                "Sign up successful.");
        signupPage.acceptAlert();
    }
    @Test
    public void verifyExistingUserSignup() {
        SignupPage signupPage = new SignupPage(driver);
        signupPage.clickSignup();
        signupPage.signup("THIRU", "THIRU@2005");
        String alertText = signupPage.getAlertText();

        System.out.println("Signup Alert: " + alertText);

        Assert.assertEquals(alertText,
                "This user already exist.");

        signupPage.acceptAlert();
    }
}
