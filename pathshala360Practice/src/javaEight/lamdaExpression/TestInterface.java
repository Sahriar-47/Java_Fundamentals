package javaEight.lamdaExpression;

@FunctionalInterface
interface Test2 {
    void display();
}

@FunctionalInterface
interface Test{
    public String great(String name);
}
public class TestInterface {
    public static void main(String[] args) {
        Test2 t2 = () -> System.out.println("hello java eight");
        Test t1 = (a) -> "welcome " + a;
        System.out.println(t1.great("Sahriar"));
        t2.display();
    }
}
