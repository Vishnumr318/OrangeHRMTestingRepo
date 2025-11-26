package PageObjectModel;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashBoardPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    private Actions actions;
    String usenme;

    public DashBoardPage(WebDriver driver){
        this.driver=driver;
        this.actions=new Actions(driver);
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js= (JavascriptExecutor) driver;
        PageFactory.initElements(driver,this);
    }
    //Using quick launch icon, making sure that the page has been loaded
    @FindBy(xpath = "//p[text()='Assign Leave']")
    WebElement Iconlocatior;

    //Assing Leave button
    @FindBy(xpath = "//*[@id='app']/div[1]/div[2]/div[2]/div/div[3]/div/div[2]/div/div[1]/button")
    WebElement AssignLeaveBtn;






    public void setAssignLeaveBtn(){
        wait.until(ExpectedConditions.visibilityOf(Iconlocatior));
        AssignLeaveBtn.click();
    }



}
