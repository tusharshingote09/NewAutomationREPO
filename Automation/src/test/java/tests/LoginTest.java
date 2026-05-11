package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import testdata.TestData;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                TestData.username,
                TestData.password);
    }
}