package javaEight.predicate;

import java.util.function.Predicate;

public class PredicateExample4 {
    public static Predicate<String> hasLen = new Predicate<String> () {
        @Override
        public boolean test(String s) {
            return s.length() > 10;
        }
    };

    public static void predicateOr() {
        String str = "SAHRIAR";
        Predicate<String> containsA = (s) ->s.contains("A");
        boolean res = containsA.or(hasLen).test(str);
        System.out.println(res);

        boolean res2 = containsA.or(hasLen).negate().test(str);
        System.out.println(res2);
    }

    public static void main(String[] args) {
        predicateOr();
    }
}
