package com.sqelab.lab05;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ShoppingCartTest {

    // This is the object we are testing. We call it "cart" everywhere.
    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart(); // create a brand new empty cart
    }

    // ==================== REQ-1: addItem ====================

    // @Test marks this method as a test. JUnit will run it automatically.
    // @DisplayName gives it a human-readable name (shown in reports).
    @Test
    @DisplayName("REQ-1: Adding a new item works")
    void testAddNewItem() {
        cart.addItem("Laptop", 1000, 1);          // Act: add a laptop
        assertEquals(1, cart.getItemCount());     // Assert: cart should have 1 item
    }

    @Test
    @DisplayName("REQ-1: Adding same item again increases quantity")
    void testAddSameItemTwice() {
        cart.addItem("Laptop", 1000, 1);          // First add: qty = 1
        cart.addItem("Laptop", 1000, 2);          // Second add: qty should become 3
        assertEquals(3, cart.getItemCount());     // Assert: total quantity is 3
    }

    // ==================== REQ-2: Invalid inputs ====================

    // assertThrows checks that the code THROWS an exception.
    // We EXPECT an error here, so the test PASSES when the error happens.
    @Test
    @DisplayName("REQ-2: Negative price throws exception")
    void testInvalidPrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            cart.addItem("Mouse", -5, 1);  // price is negative, should throw error
        });
    }

    @Test
    @DisplayName("REQ-2: Empty name throws exception")
    void testEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> {
            cart.addItem("", 100, 1);  // name is empty, should throw error
        });
    }

    // ==================== REQ-4: Discount boundaries ====================
    // This is where @ParameterizedTest saves us from writing 4 separate methods.
    // @CsvSource gives rows of data. Each row runs the test ONE time.
    // "50, true" means: percent=50, shouldBeValid=true
    @ParameterizedTest
    @CsvSource({
        "0, true",    // boundary: 0 is valid
        "50, true",   // boundary: 50 is valid (THIS WILL FAIL due to the bug!)
        "-1, false",  // boundary: -1 is invalid
        "51, false"   // boundary: 51 is invalid
    })
    void testDiscountBoundaries(int percent, boolean shouldWork) {
        if (shouldWork) {
            // If the discount is valid, applyDiscount should NOT throw
            cart.applyDiscount(percent);
            assertEquals(percent, cart.getDiscountPercent()); // check it was stored
        } else {
            // If the discount is invalid, applyDiscount SHOULD throw
            assertThrows(IllegalArgumentException.class, () -> {
                cart.applyDiscount(percent);
            });
        }
    }

    // ==================== REQ-3 & REQ-6: getTotal and getItemCount ====================

    // assertAll runs MULTIPLE checks in one test.
    // If both fail, you see BOTH errors at once (instead of stopping at the first).
    @Test
    @DisplayName("REQ-3 & REQ-6: Total and count after adding items")
    void testTotalAndCount() {
        cart.addItem("Book", 100, 2);   // 100 x 2 = 200
        cart.addItem("Pen", 10, 5);     // 10 x 5 = 50
        cart.applyDiscount(10);         // 10% off

        assertAll("check total and count",
            () -> assertEquals(225.0, cart.getTotal()),        // 250 - 10% = 225
            () -> assertEquals(7, cart.getItemCount())          // 2 + 5 = 7
        );
    }

    // ==================== REQ-5: removeItem ====================

    @Test
    @DisplayName("REQ-5: Removing an existing item returns true")
    void testRemoveExistingItem() {
        cart.addItem("Laptop", 1000, 1);
        assertTrue(cart.removeItem("Laptop"));   // should return true
        assertEquals(0, cart.getItemCount());    // cart is now empty
    }

    @Test
    @DisplayName("REQ-5: Removing a missing item returns false")
    void testRemoveMissingItem() {
        assertFalse(cart.removeItem("Ghost"));   // not in cart, should return false
    }
}