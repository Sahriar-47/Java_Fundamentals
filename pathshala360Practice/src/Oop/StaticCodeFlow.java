package Oop;

public class StaticCodeFlow {
    static int i = 10;
    static {
        methodOne();
        System.out.println("frist static block.");
    }

    public static void main(String[] args) {
        methodOne();
        System.out.println("main method.");
    }
    public static void methodOne() {
        System.out.println("from mehtod");
    }
    static {
        System.out.println("second static block.");
    }
    static int j = 20;
}
