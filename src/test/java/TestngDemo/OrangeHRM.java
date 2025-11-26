package TestngDemo;

import PageObjectModel.AssignLeavePage;
import PageObjectModel.DashBoardPage;
import PageObjectModel.SignUpPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import javax.xml.crypto.Data;

public class OrangeHRM extends Hooks {

    @Test(dataProviderClass = TestData.class, dataProvider = "creddetails",priority = 1)
        public void OrangeHRMLogin(String username,String password) throws InterruptedException {
            SignUpPage signup=new SignUpPage(driver);
            Thread.sleep(1000);
            signup.setUsernameloc(username);
            signup.setPasswordloc(password);
    }
    @Test(priority = 2)
        public void Dashnoardpage() throws InterruptedException {
            DashBoardPage dshpge = new DashBoardPage(driver);
            Thread.sleep(1000);
            dshpge.setAssignLeaveBtn();

    }
    @Test(priority = 3)
        public void Assignlvepge() throws InterruptedException {
        Thread.sleep(1000);
        AssignLeavePage asnlvepge=new AssignLeavePage(driver);
        Thread.sleep(500);
        asnlvepge.setNameinput();
        Thread.sleep(500);
        asnlvepge.setLeavetype();
        Thread.sleep(500);
        asnlvepge.setLeavefrom();
        Thread.sleep(500);
        asnlvepge.setAssignbtnclick();

    }
}
