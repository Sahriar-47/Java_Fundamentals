package exceptionHandling;

class SuperClass {
    void method() {
        System.out.println("Super class method executed");
    }
}
class SubClass extends SuperClass {
    @Override
    void method() {
        System.out.println("Subclass method excuted");
        throw new ArithmeticException("Exception in subclass");
    }
}
public class UncheckedExceptionWithOverriding {
    public static void main(String[] args) {
        SuperClass s = new SubClass();
        try {
            s.method();
        } catch (ArithmeticException e) {
            System.out.println("caught exception: "+e.getMessage());
        }
    }
}
