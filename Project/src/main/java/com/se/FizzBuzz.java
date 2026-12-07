package com.se;

public class FizzBuzz implements Condition {

    @Override
    public boolean isMatch(int number) {
        return number % 15 == 0;
    }

    @Override
    public String convert() {
        return "FizzBuzz";
    }
}
