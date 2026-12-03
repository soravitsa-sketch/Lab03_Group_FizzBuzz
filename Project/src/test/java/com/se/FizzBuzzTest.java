package com.se;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {

    private Condition fizzBuzz;

    @BeforeEach
    void setUp() {
        fizzBuzz = new FizzBuzz();
    }

    @ParameterizedTest
    @ValueSource(ints = {15, 30, 45, 60, 90})
    void isMatch_shouldReturnTrue_whenDivisibleBy15(int number) {
        assertTrue(fizzBuzz.isMatch(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5, 6, 10, 14})
    void isMatch_shouldReturnFalse_whenNotDivisibleBy15(int number) {
        assertFalse(fizzBuzz.isMatch(number));
    }

    @Test
    void convert_shouldReturnFizzBuzz() {
        assertEquals("FizzBuzz", fizzBuzz.convert());
    }
}