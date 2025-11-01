package javaEight.lamdaExpression;

@FunctionalInterface
interface Functional {
    int operation(int a, int b);
}
@FunctionalInterface
interface Square {
    int calculate(int x);
}
public class MultiParam {
    public static void main(String[] args) {
        Functional add = (a, b) -> a + b;
        Functional mul = (a, b) -> a * b;

        Square s = (int x) -> x*x;
        System.out.println(s.calculate(5));
        System.out.println(add.operation(10, 20));
        System.out.println(mul.operation(10, 20));
    }
}
