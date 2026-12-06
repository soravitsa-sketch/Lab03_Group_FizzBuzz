package com.se;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        FizzBuzzEngine engine = new FizzBuzzEngine(
                List.of(new FizzBuzz(), new Fizz(), new Buzz()));
        engine.run(100);
    }
}
