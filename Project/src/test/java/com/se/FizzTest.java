package com.se;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class FizzTest {

    private Condition fizz;

    @BeforeEach
    void setUp() {
        fizz = new Fizz();
    }

    @ParameterizedTest
    @ValueSource(ints = {3, 6, 9, 12, 15, 18})
    void isMatch_shouldReturnTrue_whenDivisibleBy3Only(int number) {
        assertTrue(fizz.isMatch(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 4, 5, 9, 10})
    void isMatch_shouldReturnFalse_whenNotDivisibleBy3(int number) {
        assertFalse(fizz.isMatch(number));
    }

    @Test
    void convert_shouldReturnFizz() {
        assertEquals("Fizz", fizz.convert());
    }
}