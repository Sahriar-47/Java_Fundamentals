package exceptionHandling;

public class ExceptionExample {
    public static void main(String[] args) {
        try {
            int res = 10/0;
        }catch (ArithmeticException e) {
            System.out.println("Caught arithmatic exception: " +e.getMessage());
        }
        try {
            String s = null;
            System.out.println(s.length());
        }catch (NullPointerException e) {
            System.out.println("Caught Nullpointer exception: " +e.getMessage());
        }
        finally {
            System.out.println("I will always execute");
        }
    }
}
