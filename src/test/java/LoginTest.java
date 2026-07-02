package com.pragma.automation;

import io.appium.java_client.MobileElement;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class LoginTest extends TestBase {

    @Test
    public void testLogin() {
        MobileElement usernameField = driver.findElementById("com.yourapp.package:id/username");
        MobileElement passwordField = driver.findElementById("com.yourapp.package:id/password");
        MobileElement loginButton = driver.findElementById("com.yourapp.package:id/loginButton");

        usernameField.sendKeys("testuser");
        passwordField.sendKeys("testpassword");
        loginButton.click();

        MobileElement welcomeMessage = driver.findElementById("com.yourapp.package:id/welcomeMessage");
        assertEquals(welcomeMessage.getText(), "Welcome, testuser");
    }
}