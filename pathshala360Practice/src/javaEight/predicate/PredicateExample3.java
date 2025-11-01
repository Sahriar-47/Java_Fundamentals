package javaEight.predicate;

import java.util.function.Predicate;

public class PredicateExample3 {
    static void pred(int num, Predicate<Integer> predicate) {
        if(predicate.test(num)) {
            System.out.println("number is: "+ num);
        }
    }

    public static void main(String[] args) {
        pred(10, (i) -> (i %2 == 0));
    }
}
