package TestngDemo;

import org.testng.annotations.DataProvider;

public class TestData {

    @DataProvider
    public Object[][] creddetails() {
        return new Object[][]{
                {"Admin", "admin123"}
        };
    }
}
