package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    private WebDriver driver;
    private By screenTitle = By.cssSelector("#rightPanel > h1");
    private By firstName = By.id("customer.firstName");
    private By lastName = By.id("customer.lastName");
    private By addressField = By.id("customer.address.street");
    private By cityField =By.id("customer.address.city");
    private By stateField =By.id("customer.address.state");
    private By zipCodeField = By.id("customer.address.zipCode");
    private By phoneNumberField = By.id("customer.address.zipCode");
    private By ssnField = By.id("customer.ssn");
    private By userNameField = By.id("customer.username");
    private By passwordField = By.id("customer.password");
    private By confirmPasswordField = By.id("repeatedPassword");
    private By registerBtn = By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input");


    public RegisterPage(WebDriver driver){
        this.driver=driver;
    }

    public String getScreenTitle(){
        return driver.findElement(screenTitle).getText();
    }

    public void setFirstName(String inputFirstName){
        driver.findElement(firstName).sendKeys(inputFirstName);
    }

    public void setLastName(String inputLastName){
        driver.findElement(lastName).sendKeys(inputLastName);
    }

    public void setAddress(String inputAddress){
        driver.findElement(addressField).sendKeys(inputAddress);
    }

    public void setCity(String inputCity){
        driver.findElement(cityField).sendKeys(inputCity);
    }

    public void setState(String inputState){
        driver.findElement(stateField).sendKeys(inputState);
    }

    public void setZipCode(String inputZipCode){
        driver.findElement(zipCodeField).sendKeys(inputZipCode);
    }

    public void setPhoneNumber(String inputPhoneNumber){
        driver.findElement(phoneNumberField).sendKeys(inputPhoneNumber);
    }

    public void setSsn(String inputSSN){
        driver.findElement(ssnField).sendKeys(inputSSN);
    }

    public void setUsername(String inputUserName){
        driver.findElement(userNameField).sendKeys(inputUserName);
    }

    public void setPasswordField(String inputPassword){
        driver.findElement(passwordField).sendKeys(inputPassword);
    }

    public void repeatPassword(String inputConfirmPassword){
        driver.findElement(confirmPasswordField).sendKeys(inputConfirmPassword);
    }

    public AccountServicePage clickOnRegisterBtn(){
        driver.findElement(registerBtn).click();
        return new AccountServicePage(driver);
    }


}
