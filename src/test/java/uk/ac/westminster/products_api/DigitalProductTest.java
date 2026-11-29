
package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private DigitalProduct ebook;

    @BeforeEach
    void setUp() {
        ebook = new DigitalProduct(
                1L,
                "E-book",
                9.99,
                "/download/ebook",
                4.2
        );
    }

    @Test
    void shouldApplyDiscountWhenRateIsTenPercent() {
        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldApplyDiscountWhenRateIsZero() {
        ebook.applyDiscount(0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldApplyDiscountWhenRateIsTwentyPercent() {
        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountWhenRateIsNegative() {
        assertThrows(IllegalArgumentException.class, () ->
                ebook.applyDiscount(-0.01)
        );
    }

    @Test
    void shouldRejectDiscountWhenRateExceedsTwentyPercent() {
        assertThrows(IllegalArgumentException.class, () ->
                ebook.applyDiscount(0.21)
        );
    }

    @Test
    void shouldKeepOriginalPriceWhenDiscountIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                ebook.applyDiscount(0.21)
        );

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}
