package javaEight.supplier;
import java.util.function.Supplier;
public class supplierExample {
    public static void main(String[] args) {
        Supplier<Double> supplier = () -> Math.random();
        System.out.println(supplier.get());
    }
}
