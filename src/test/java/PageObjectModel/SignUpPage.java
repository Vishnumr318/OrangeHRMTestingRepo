package PageObjectModel;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignUpPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    private Actions actions;

    public SignUpPage(WebDriver driver){
        this.driver=driver;
        this.actions=new Actions(driver);
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js= (JavascriptExecutor) driver;
        PageFactory.initElements(driver,this);
    }
    //Username location
    @FindBy(name = "username")
    WebElement usernameloc;

    //Password location
    @FindBy(name = "password")
    WebElement passwordloc;


    //Implementing Methods
    public void setUsernameloc(String username){
        wait.until(ExpectedConditions.visibilityOf(usernameloc));
        usernameloc.clear();
        usernameloc.sendKeys(username, Keys.ENTER);
    }
    public void setPasswordloc(String password){
        passwordloc.sendKeys(password,Keys.ENTER);
    }













}
