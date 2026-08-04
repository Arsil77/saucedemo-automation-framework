package test;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class DataDrivenLoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            { "standard_user", "secret_sauce", true, "" },
            { "locked_out_user", "secret_sauce", false, "Sorry, this user has been locked out." },
            { "wrong_user", "wrong_pass", false, "Username and password do not match" }
        };
    }

    @Test(dataProvider = "loginData")
    public void testLoginWithMultipleUsers(String username, String password, boolean expectedSuccess, String expectedErrorSnippet) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        if (expectedSuccess) {
            Assert.assertTrue(loginPage.isLoginSuccessful(), "Expected login to succeed for user: " + username);
        } else {
            Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected error message for user: " + username);
            String actualError = loginPage.getErrorMessage();
            Assert.assertTrue(actualError.contains(expectedErrorSnippet),
                "Error message mismatch for user: " + username + " | Got: " + actualError);
        }
    }
}