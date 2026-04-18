package com.srm.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.srm.demoblaze.base.BaseTest;
import com.srm.demoblaze.model.UserCredentials;
import com.srm.demoblaze.pages.LoginModalPage;
import com.srm.demoblaze.pages.SignUpModalPage;
import com.srm.demoblaze.testdata.TestDataFactory;

public class FormValidationTests extends BaseTest {

    @Test(description = "Attempt to sign up with an already-existing username and verify the alert message")
    public void verifyExistingUsernameShowsSignUpAlert() {
        UserCredentials userCredentials = registerNewUser();

        String alertText = homePage.openSignUpModal()
                .signUp(userCredentials.getUsername(), userCredentials.getPassword());

        Assert.assertTrue(alertText.contains("This user already exist"),
                "Unexpected duplicate-user alert message: " + alertText);
    }

    @Test(description = "Attempt to log in with an empty username and verify the alert behavior")
    public void verifyEmptyUsernameShowsLoginAlert() {
        String alertText = homePage.openLoginModal().loginExpectingAlert("", "samplePassword");

        Assert.assertTrue(alertText.contains("Please fill out Username and Password"),
                "Unexpected empty-username login alert message: " + alertText);
    }

    @Test(description = "Verify all modal fields accept and retain the entered text correctly")
    public void verifyModalFieldsRetainEnteredText() {
        UserCredentials userCredentials = TestDataFactory.getPrimaryExcelUser();

        SignUpModalPage signUpModalPage = homePage.openSignUpModal();
        signUpModalPage.enterUsername(userCredentials.getUsername()).enterPassword(userCredentials.getPassword());
        Assert.assertEquals(signUpModalPage.getEnteredUsername(), userCredentials.getUsername());
        Assert.assertEquals(signUpModalPage.getEnteredPassword(), userCredentials.getPassword());
        signUpModalPage.closeModal();

        LoginModalPage loginModalPage = homePage.openLoginModal();
        loginModalPage.enterUsername(userCredentials.getUsername()).enterPassword(userCredentials.getPassword());
        Assert.assertEquals(loginModalPage.getEnteredUsername(), userCredentials.getUsername());
        Assert.assertEquals(loginModalPage.getEnteredPassword(), userCredentials.getPassword());
        loginModalPage.closeModal();
    }
}
