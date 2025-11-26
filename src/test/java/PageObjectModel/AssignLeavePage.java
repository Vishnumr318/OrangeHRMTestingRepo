package PageObjectModel;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AssignLeavePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    private Actions actions;


    public AssignLeavePage(WebDriver driver){
        this.driver= driver;
        this.wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions=new Actions(driver);
        this.js=(JavascriptExecutor) driver;
        PageFactory.initElements(driver,this);
    }
    //Obtaiing username from the Dashboard
    @FindBy(xpath = "//p[contains(@class, 'oxd-userdropdown-name')]")
    WebElement userName;

    //Name Input
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    WebElement nameinput;

    //Name suggestions
    @FindBy(xpath = "//div[@class='oxd-autocomplete-dropdown --positon-bottom']")
    WebElement toclick;

    //Leave Type
    @FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")
    WebElement leavetype;

    //Leave From Date
    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    WebElement leavefrom;

    //click on days left
    @FindBy(xpath = "//label[text()='Leave Balance']")
    WebElement clickingdaysleft;

    //Assign button click
    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    WebElement assignbtnclick;






    public void setNameinput() throws InterruptedException {
        String usenme=userName.getText();
        System.out.println(usenme);
        nameinput.click();
        nameinput.clear();
        nameinput.sendKeys(usenme);
        Thread.sleep(3000);
        toclick.click();}

    public void setLeavetype(){
        leavetype.click();
        actions.sendKeys(Keys.ARROW_DOWN)
                .sendKeys(Keys.ARROW_DOWN)
                .sendKeys(Keys.ARROW_DOWN)
                .sendKeys(Keys.ARROW_DOWN)
                .sendKeys(Keys.ENTER)
                .perform();}

    public void setLeavefrom(){
        leavefrom.sendKeys("2025-20-11");
        clickingdaysleft.click();
    }
    public void setAssignbtnclick(){
        assignbtnclick.click();
    }

    }


