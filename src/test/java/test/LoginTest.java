package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginShouldShowProductsPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        String title = productsPage.getPageTitle();

        Assert.assertEquals(title, "Products", "Products page title did not match after login");
    }

    @Test
    public void invalidLoginShouldShowError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong_user", "wrong_password");

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message was not displayed for invalid login");
    }
}