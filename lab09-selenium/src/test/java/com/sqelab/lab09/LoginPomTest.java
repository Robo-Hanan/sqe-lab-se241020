package com.sqelab.lab09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.sqelab.lab09.pages.HomePage;
import com.sqelab.lab09.pages.LoginPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class LoginPomTest extends BaseTest {

    @Test
    void validUserSeesTheWelcomeMessage() {
        new LoginPage(driver).open().login("student", "sqe123");
        assertEquals("Welcome, student",
                new HomePage(driver).welcomeText());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/invalid-logins.csv", numLinesToSkip = 1)
    void invalidLoginShowsTheRightMessage(
            String user, String password, String expected) {
        LoginPage page = new LoginPage(driver).open();
        page.login(user, password);
        assertEquals(expected, page.message());
    }
}
