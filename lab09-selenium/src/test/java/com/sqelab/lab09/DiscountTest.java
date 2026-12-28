package com.sqelab.lab09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.sqelab.lab09.pages.DiscountPage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class DiscountTest extends BaseTest {

    @ParameterizedTest(name = "amount ''{0}'' -> {1}")
    @CsvFileSource(resources = "/discount-data.csv", numLinesToSkip = 1)
    void payableAmountFollowsTheDiscountRules(String amount, String expected) {
        DiscountPage page = new DiscountPage(driver).open();
        assertEquals(expected, page.payableFor(amount));
    }
}
