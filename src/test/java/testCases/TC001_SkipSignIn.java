package testCases;

import org.testng.annotations.Test;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_SkipSignIn extends BaseClass {
@Test
    public void Skip_SignIn() {
        HomePage hp = new HomePage(driver);
        hp.clickSkipLogin();

    }
}
