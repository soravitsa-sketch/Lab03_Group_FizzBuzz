package com.se;

public class FizzBuzz extends Condition {

    @Override
    public boolean isMatch(int number) {
        return number % 15 == 0;
    }

    @Override
    public String convert() {
        return "FizzBuzz";
    }
}
