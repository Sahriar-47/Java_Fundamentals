package javaEight.predicate;

import java.util.function.Predicate;

public class PredicateExample2 {
    public static void main(String[] args) {
        Predicate<Integer> greaterThanTen = (i) -> (i > 10);
        Predicate<Integer> lessThanTwenty = (i) -> (i < 20);

        boolean res = greaterThanTen.and(lessThanTwenty).test(15);
        boolean res2 = greaterThanTen.and(lessThanTwenty).negate().test(15);
        System.out.println(res);
        System.out.println(res2);
    }
}
