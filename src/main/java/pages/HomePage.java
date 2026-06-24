package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    private By registerLink = By.linkText("Register");
    //public Homepage homepage;

    public HomePage(WebDriver driver){
        this.driver=driver;
    }

   public void clickLinkText(String linkText){
        driver.findElement(By.linkText(linkText)).click();
    }

    public RegisterPage clickOnRegisterLink(String linkText){
        //driver.findElement(registerLink).click();
        clickLinkText(linkText);
        return new RegisterPage(driver);
    }

}
