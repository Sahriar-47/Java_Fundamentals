package javaEight.predicate;

import java.util.function.Predicate;

public class PredicateExample1 {
    public static void main(String[] args) {
        Predicate<Integer> check = i -> (i < 15);

        System.out.println(check.test(10));
    }
}
