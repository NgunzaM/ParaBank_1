package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountServicePage {

    private WebDriver driver;
    private By welcomeText = By.xpath("//*[@id=\"rightPanel\"]/p");


    public AccountServicePage(WebDriver driver) {
        this.driver=driver;
    }

    public String getWelcomeText (){
        return driver.findElement(welcomeText).getText();
    }
}
