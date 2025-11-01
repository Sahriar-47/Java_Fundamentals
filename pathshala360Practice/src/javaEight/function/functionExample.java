package javaEight.function;

import java.util.function.Function;
public class functionExample {
    public static void main(String[] args) {
        Function<Integer, Double> half = a -> a / 2.0;

        Function<Integer, Double> half2 = half.andThen(a -> a * 3.0);
        Function<Integer, Double> half3 = half.compose(a -> a * 3);
        Function<Integer, Integer> f = Function.identity();
        System.out.println(half.apply(10));
        System.out.println(half2.apply(10));
        System.out.println(half3.apply(10));
        System.out.println(f.apply(10));
    }
}
