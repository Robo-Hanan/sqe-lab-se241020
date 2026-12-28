package com.sqelab.lab09;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

@ExtendWith(ScreenshotOnFailure.class)
public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    void openBrowser() {
        driver = new ChromeDriver();
    }

    @AfterEach
    void closeBrowser() {
        driver.quit();
    }
}
