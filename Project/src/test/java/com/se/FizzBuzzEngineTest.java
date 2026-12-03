package com.se;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.Condition;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzEngineTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUpStreams() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    private String[] outputLines() {
        String text = outContent.toString().trim();
        return text.isEmpty() ? new String[0] : text.split(System.lineSeparator());
    }

    @Test
    void run_shouldPrintNothing_whenLimitIsZero() {
        FizzBuzzEngine engine = new FizzBuzzEngine(List.of(new Fizz()));

        engine.run(0);

        assertEquals(0, outputLines().length);
    }

    @Test
    void run_shouldPrintNumbers_whenNoConditions() {
        FizzBuzzEngine engine = new FizzBuzzEngine(Collections.emptyList());

        engine.run(3);

        assertArrayEquals(new String[]{"1", "2", "3"}, outputLines());
    }

    @Test
    void run_shouldPrintConvertedValue_whenConditionMatches() {
        FizzBuzzEngine engine = new FizzBuzzEngine(List.of(new Fizz()));

        engine.run(10);

        String[] expected = {
                "1", "2", "Fizz", "4", "5",
                "Fizz", "7", "8", "Fizz", "10"
        };
        assertArrayEquals(expected, outputLines());
    }

    @Test
    void run_shouldPrintCorrectFizzBuzzSequence_upTo15() {
        FizzBuzzEngine engine = new FizzBuzzEngine(
                Arrays.asList(new FizzBuzz(), new Fizz(), new Buzz()));

        engine.run(15);

        String[] expected = {
                "1", "2", "Fizz", "4", "Buzz",
                "Fizz", "7", "8", "Fizz", "Buzz",
                "11", "Fizz", "13", "14", "FizzBuzz"
        };
        assertArrayEquals(expected, outputLines());
    }
}
