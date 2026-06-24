package baseTest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountServicePage;
import pages.HomePage;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(RegisterTest.class);

    //public HomePage homePage;

    @Test
    public void registerSuccessfully(){
        RegisterPage registerPage = homePage.clickOnRegisterLink("Register");
        Assert.assertTrue(registerPage.getScreenTitle().contains("Signing up is easy!"));
        System.out.println("Register screen is displayed as "  +  registerPage.getScreenTitle());
       // log.atInfo("testing");
        registerPage.setFirstName("TestFirsName");
        registerPage.setLastName("TestLastName");
        registerPage.setAddress("testaddress1");
        registerPage.setCity("testcity1");
        registerPage.setState("testState1");
        registerPage.setZipCode("112233");
        registerPage.setPhoneNumber("1234567890");
        registerPage.setSsn("1234567890");
        registerPage.setUsername("testusername22");
        registerPage.setPasswordField("testpassword");
        registerPage.repeatPassword("testpassword");

        AccountServicePage accountServicePage = registerPage.clickOnRegisterBtn();
        Assert.assertTrue(accountServicePage.getWelcomeText().contains("Your account was created successfully. You are now logged in"));


    }
}
