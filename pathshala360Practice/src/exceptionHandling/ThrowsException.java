package exceptionHandling;

public class ThrowsException {
    static void fun() throws IllegalAccessException {
        System.out.println("Inside fun()");
        //throw new IllegalAccessException("demo");
    }
    public static void main(String[] args) throws InterruptedException{
        Thread.sleep(1000);
        System.out.println("Hello Sahriar");

        try {
            fun();
        } catch (IllegalAccessException e) {
            System.out.println("Caught in main.");
        }
    }
}
