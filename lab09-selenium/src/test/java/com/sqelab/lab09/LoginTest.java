package com.sqelab.lab09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class LoginTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void openBrowser() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(Path.of("site", "login.html").toUri().toString());
    }

    @AfterEach
    void closeBrowser() {
        driver.quit();
    }

    private void login(String user, String password) {
        driver.findElement(By.id("username")).sendKeys(user);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.className("btn-login")).click();
    }

    @Test
    void validUserSeesTheWelcomeMessage() {
        login("student", "sqe123");
        String text = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.id("welcome"))).getText();
        assertEquals("Welcome, student", text);
    }

    @Test
    void wrongPasswordShowsAnError() {
        login("student", "wrong");
        assertEquals("Invalid username or password",
                driver.findElement(By.cssSelector("#message")).getText());
    }

    @Test
    void logoutReturnsToTheLoginPage() {
        login("student", "sqe123");
        wait.until(ExpectedConditions
                .elementToBeClickable(By.linkText("Logout"))).click();
        wait.until(ExpectedConditions.titleIs("SQE Portal - Login"));
        assertEquals("Login",
                driver.findElement(By.xpath("//h1")).getText());
    }
}
