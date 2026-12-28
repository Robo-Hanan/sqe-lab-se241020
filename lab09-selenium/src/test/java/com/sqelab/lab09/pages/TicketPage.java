package com.sqelab.lab09.pages;

import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Page object for site/ticket.html: all locators and actions of the booking page. */
public class TicketPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By heading = By.tagName("h1");
    private final By customerName = By.id("customerName");
    private final By seats = By.id("seats");
    private final By promoCode = By.id("promo");
    private final By bookButton = By.id("book");
    private final By result = By.id("result");

    public TicketPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public TicketPage open() {
        driver.get(Path.of("site", "ticket.html").toUri().toString());
        return this;
    }

    public String title() {
        return driver.getTitle();
    }

    public String heading() {
        return driver.findElement(heading).getText();
    }

    public TicketPage enterName(String value) {
        type(customerName, value);
        return this;
    }

    public TicketPage enterSeats(String value) {
        type(seats, value);
        return this;
    }

    public TicketPage enterPromo(String value) {
        type(promoCode, value);
        return this;
    }

    public TicketPage clickBook() {
        driver.findElement(bookButton).click();
        return this;
    }

    /** Fills the whole form, presses Book and returns the message. */
    public String book(String name, String seatCount, String promo) {
        return enterName(name).enterSeats(seatCount).enterPromo(promo)
                .clickBook().resultText();
    }

    /** Waits until the result paragraph has text, then returns it. */
    public String resultText() {
        return wait.until(d -> {
            String text = d.findElement(result).getText();
            return text.isEmpty() ? null : text;
        });
    }

    private void type(By locator, String value) {
        WebElement field = driver.findElement(locator);
        field.clear();
        if (value != null) {
            field.sendKeys(value);
        }
    }
}
