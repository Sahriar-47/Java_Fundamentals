package exceptionHandling;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
//
//public class ThrowExceptionExample {
//    static void calculate() {
//        int numerator = 5;
//        int denominator = 0;
//        if(denominator == 0) {
//            throw new ArithmeticException("Can't divide by zero.");
//        }
//        else {
//            System.out.println(numerator/denominator);
//        }
//    }
//    public static void main(String[] args) {
//        try {
//            calculate();
//        } catch (ArithmeticException e) {
//            System.out.println(e.getMessage());
//        }
//    }
//}
public class ThrowExceptionExample {
    public static void main(String[] args) {
        try {
            validateAge(15);  // may throw exception
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues...");
    }

    static void validateAge(int age) {
        if (age < 18) {
            // throw exception
            throw new IllegalArgumentException("Age must be 18 or older!");
        }
        System.out.println("Welcome, you are old enough!");
    }
}
