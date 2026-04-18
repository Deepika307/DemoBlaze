package com.srm.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.srm.demoblaze.base.BaseTest;
import com.srm.demoblaze.pages.HomePage;
import com.srm.demoblaze.model.UserCredentials;
import com.srm.demoblaze.testdata.TestDataFactory;

public class AuthenticationTests extends BaseTest {

    @DataProvider(name = "loginScenarios")
    public Object[][] loginScenarios() {
        UserCredentials userCredentials = TestDataFactory.getPrimaryExcelUser();
        return new Object[][] {
                { userCredentials, true, "Welcome" },
                { userCredentials, false, "Wrong password" }
        };
    }

    @Test(description = "Verify successful sign-up with a unique username derived from Excel data")
    public void verifySuccessfulSignupWithUniqueCredentials() {
        UserCredentials userCredentials = registerNewUser();
        Assert.assertTrue(
                userCredentials.getUsername().startsWith(TestDataFactory.getPrimaryExcelUser().getUsername() + "_"),
                "Username generation failed.");
    }

    @Test(dataProvider = "loginScenarios",
            description = "Verify login using Excel-based credentials with a fresh signup before login")
    public void verifyLoginUsingExcelData(UserCredentials excelUser, boolean shouldLoginSucceed, String expectedMessage) {
        UserCredentials signedUpUser = TestDataFactory.createUniqueSignupUserFrom(excelUser);
        String signUpAlert = homePage.openSignUpModal()
                .signUp(signedUpUser.getUsername(), signedUpUser.getPassword());
        Assert.assertTrue(signUpAlert.contains("Sign up successful"),
                "Unexpected sign-up alert: " + signUpAlert);
        homePage = new HomePage(driver).open();

        if (shouldLoginSucceed) {
            homePage.openLoginModal().login(signedUpUser.getUsername(), signedUpUser.getPassword());
            homePage.waitForWelcomeUser(signedUpUser.getUsername());
            Assert.assertTrue(homePage.getWelcomeUsernameText().contains(signedUpUser.getUsername()),
                    "Login success but username not displayed.");
        } else {
            String alertText = homePage.openLoginModal()
                    .loginExpectingAlert(signedUpUser.getUsername(),
                            TestDataFactory.createWrongPasswordFor(signedUpUser));
            Assert.assertTrue(alertText.contains(expectedMessage),
                    "Unexpected login alert: " + alertText);
        }
    }

    @Test(description = "Verify logout removes username")
    public void verifyLogoutRemovesUsernameFromNavbar() {
        UserCredentials userCredentials = registerNewUser();
        loginWith(userCredentials);

        homePage.clickLogout();

        Assert.assertFalse(homePage.isWelcomeUserVisible(),
                "Username still visible after logout.");
    }
}
