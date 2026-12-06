package com.se;

public class Buzz extends Condition {

    @Override
    public boolean isMatch(int number) {
        return number % 5 == 0;
    }

    @Override
    public String convert() {
        return "Buzz";
    }
}
