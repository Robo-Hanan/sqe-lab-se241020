package com.sqelab.lab09.pages;

import java.nio.file.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DiscountPage {

    private final WebDriver driver;
    private final By amount = By.id("amount");
    private final By calculate = By.id("calculate");
    private final By result = By.id("result");

    public DiscountPage(WebDriver driver) {
        this.driver = driver;
    }

    public DiscountPage open() {
        driver.get(Path.of("site", "discount.html").toUri().toString());
        return this;
    }

    public DiscountPage enterAmount(String value) {
        driver.findElement(amount).clear();
        driver.findElement(amount).sendKeys(value);
        return this;
    }

    public DiscountPage calculate() {
        driver.findElement(calculate).click();
        return this;
    }

    public String result() {
        return driver.findElement(result).getText();
    }

    public String payableFor(String value) {
        return enterAmount(value).calculate().result();
    }
}
