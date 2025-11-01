package javaEight.methodReference;
import java.util.Arrays;

public class MethodExample {
    public static void print(String s) {
        System.out.println(s);
    }
    public static void main(String[] args) {
        String[] names = {"sahriar", "ahmad", "tarek"};
        Arrays.stream(names).forEach(MethodExample::print);
    }
}
