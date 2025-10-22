package TestCases;

import org.testng.annotations.Test;
import pageObjects.Users;

public class UsersTest extends BaseTest{

    @Test(priority = 6, dependsOnMethods = "TestCases.LoginTest.testLogin")
    public void testUser() throws InterruptedException {
        users = new Users();
        users.usersearch();
        users.enterEmailsearch("peace@yopmail.com");
    }
}
