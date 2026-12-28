package com.sqelab.lab09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.sqelab.lab09.pages.TicketPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

/**
 * Ticket booking tests. BaseTest opens and closes Chrome, and
 * ScreenshotOnFailure saves a picture in target/screenshots when a test fails.
 * This class contains no locators: they are all in TicketPage.
 */
class TicketTest extends BaseTest {

    private TicketPage page;

    @BeforeEach
    void openTicketPage() {
        page = new TicketPage(driver).open();
    }

    @Test
    void pageShowsTheBookingForm() {
        assertEquals("SQE Portal - Ticket Booking", page.title());
        assertEquals("Ticket Booking", page.heading());
    }

    @ParameterizedTest(name = "{0} books {1} seat(s), promo ''{2}'' -> {3}")
    @CsvFileSource(resources = "/ticket-valid.csv", numLinesToSkip = 1)
    void validBookingShowsTheTotal(String name, String seats, String promo,
            String expected) {
        assertEquals(expected, page.book(name, seats, promo));
    }

    @ParameterizedTest(name = "name ''{0}'', seats ''{1}'', promo ''{2}'' -> {3}")
    @CsvFileSource(resources = "/ticket-invalid.csv", numLinesToSkip = 1)
    void invalidBookingShowsTheRightMessage(String name, String seats,
            String promo, String expected) {
        assertEquals(expected, page.book(name, seats, promo));
    }

    @Test
    void emptyPromoCodeIsAllowed() {
        assertEquals("Booked. Total: Rs. 1000", page.book("Sara", "2", ""));
    }

    @Test
    void correctedFormCanBeBookedAfterAnError() {
        assertEquals("Seats must be between 1 and 5", page.book("Sara", "9", ""));
        assertEquals("Booked. Total: Rs. 1800",
                page.enterSeats("4").enterPromo("SAVE10").clickBook().resultText());
    }
}
