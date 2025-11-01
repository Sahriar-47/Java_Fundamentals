package Generics;

public class GenericMethod {
    static <T> void genericDisplay(T element) {
        System.out.println(element.getClass().getName() + "=  " +element);
    }

    public static void main(String[] args) {
        genericDisplay("hello");
        genericDisplay(47);
        genericDisplay(3.60);
    }
}

