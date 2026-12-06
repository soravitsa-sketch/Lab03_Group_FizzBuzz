package com.se;

public class Fizz extends Condition {

    @Override
    public boolean isMatch(int number) {
        return number % 3 == 0;
    }

    @Override
    public String convert() {
        return "Fizz";
    }
}
