package com.sqelab.lab09;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class ContactTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void openBrowser() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(Path.of("site", "contact.html").toUri().toString());
    }

    @AfterEach
    void closeBrowser() {
        driver.quit();
    }

    // Locator types used: id, name, className, cssSelector, xpath, linkText, tagName
    private void fillForm(String name, String email, String message) {
        driver.findElement(By.id("name")).sendKeys(name);
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.className("message-box")).sendKeys(message);
        driver.findElement(By.xpath("//button[text()='Send']")).click();
    }

    private String status() {
        return driver.findElement(By.cssSelector("#status")).getText();
    }

    @Test
    void validFormShowsThankYouAfterADelay() {
        fillForm("Ayesha", "ayesha@dsu.edu.pk", "When is the next lab?");
        String text = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.id("thanks"))).getText();
        assertEquals("Thank you, Ayesha", text);
    }

    @ParameterizedTest(name = "empty field: name=''{0}'' email=''{1}'' message=''{2}''")
    @CsvSource({
        "'', ayesha@dsu.edu.pk, Hello",
        "Ayesha, '', Hello",
        "Ayesha, ayesha@dsu.edu.pk, ''",
        "'', '', ''"
    })
    void emptyFieldShowsRequiredMessage(String name, String email, String message) {
        fillForm(name, email, message);
        assertEquals("All fields are required", status());
    }

    @ParameterizedTest(name = "invalid email: {0}")
    @CsvSource({
        "ayesha.dsu.edu.pk",
        "@dsu.edu.pk"
    })
    void invalidEmailShowsAnError(String email) {
        fillForm("Ayesha", email, "Hello");
        assertEquals("Enter a valid email", status());
    }

    @Test
    void aboutPageAndBackToContact() {
        driver.findElement(By.linkText("About Us")).click();
        wait.until(ExpectedConditions.titleIs("SQE Portal - About Us"));
        assertEquals("About Us", driver.findElement(By.tagName("h1")).getText());

        driver.findElement(By.linkText("Back to Contact")).click();
        wait.until(ExpectedConditions.titleIs("SQE Portal - Contact Us"));
        assertEquals("SQE Portal - Contact Us", driver.getTitle());
        assertTrue(driver.findElement(By.id("name")).isDisplayed());
    }
}
