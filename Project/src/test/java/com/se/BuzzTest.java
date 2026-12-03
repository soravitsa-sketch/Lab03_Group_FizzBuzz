package com.se;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class BuzzTest {

    private Condition buzz;

    @BeforeEach
    void setUp() {
        buzz = new Buzz();
    }

    @ParameterizedTest
    @ValueSource(ints = {5, 10, 20, 25, 35, 50})
    void isMatch_shouldReturnTrue_whenDivisibleBy5Only(int number) {
        assertTrue(buzz.isMatch(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 6, 9})
    void isMatch_shouldReturnFalse_whenNotDivisibleBy5(int number) {
        assertFalse(buzz.isMatch(number));
    }

    @Test
    void convert_shouldReturnBuzz() {
        assertEquals("Buzz", buzz.convert());
    }
}