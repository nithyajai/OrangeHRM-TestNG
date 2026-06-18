package com.nithya.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        // Initialize browser
        driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Implicit wait (basic fallback)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Optional: delete cookies for clean session
        driver.manage().deleteAllCookies();
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}