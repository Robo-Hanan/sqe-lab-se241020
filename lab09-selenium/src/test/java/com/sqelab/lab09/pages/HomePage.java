package com.sqelab.lab09.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private final WebDriverWait wait;
    private final By welcome = By.id("welcome");

    public HomePage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String welcomeText() {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(welcome)).getText();
    }
}
