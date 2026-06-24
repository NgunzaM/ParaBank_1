package baseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class BaseTest {

    private WebDriver driver;
    String BASEURL = "https://parabank.parasoft.com/";
    protected HomePage homePage;

    @BeforeClass
    public void setUp(){
        driver = new ChromeDriver();
        driver.get(BASEURL);
        driver.manage().window().maximize();
        System.out.println("title name " + driver.getTitle());
        homePage = new HomePage(driver);

    }


}
