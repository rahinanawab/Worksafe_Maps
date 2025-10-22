package TestCases;

import org.testng.annotations.Test;
import pageObjects.Worksite;

public class WorksiteTest extends BaseTest{
    @Test(priority = 2, dependsOnMethods = "TestCases.LoginTest.testLogin")
    public void testWorksite() throws InterruptedException {
        worksite = new Worksite();
        worksite.worksitetab();
        worksite.createButton();
    }
}
