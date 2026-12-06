package com.se;

import java.util.List;
import java.util.Objects;

public class FizzBuzzEngine {

    private final List<Condition> conditions;

    public FizzBuzzEngine(List<Condition> conditions) {
        this.conditions = List.copyOf(Objects.requireNonNull(conditions, "conditions"));
    }

    public void run(int limit) {
        for (int number = 1; number <= limit; number++) {
            String output = Integer.toString(number);
            for (Condition condition : conditions) {
                if (condition.isMatch(number)) {
                    output = condition.convert();
                    break;
                }
            }
            System.out.println(output);
        }
    }
}
