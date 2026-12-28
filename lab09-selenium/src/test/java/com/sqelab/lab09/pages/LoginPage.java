package com.sqelab.lab09.pages;

import java.nio.file.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final WebDriver driver;
    private final By username = By.id("username");
    private final By password = By.name("password");
    private final By signIn = By.className("btn-login");
    private final By message = By.id("message");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage open() {
        driver.get(Path.of("site", "login.html").toUri().toString());
        return this;
    }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(signIn).click();
    }

    public String message() {
        return driver.findElement(message).getText();
    }
}
