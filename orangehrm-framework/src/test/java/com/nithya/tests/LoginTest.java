package com.nithya.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
                {"Admin", "admin123"},      // Valid Login
                {"Admin", "wrong123"},      // Invalid Password
                {"wrongUser", "admin123"}   // Invalid Username
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open Application
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Enter Username
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
                .sendKeys(username);

        // Enter Password
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")))
                .sendKeys(password);

        // Click Login
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit']")))
                .click();

        System.out.println("Executed with: " + username + " / " + password);

        // VALID LOGIN
        if (username.equals("Admin") && password.equals("admin123")) {

            wait.until(ExpectedConditions.urlContains("dashboard"));

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("dashboard"),
                    "Valid login failed!");

            System.out.println("Valid Login Passed");

        }
        // INVALID LOGIN
        else {

            By errorMessage =
                    By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));

            String actualMessage =
                    driver.findElement(errorMessage).getText();

            Assert.assertEquals(
                    actualMessage,
                    "Invalid credentials",
                    "Expected error message not displayed!");

            System.out.println("Invalid Login Validation Passed");
        }
    }
}