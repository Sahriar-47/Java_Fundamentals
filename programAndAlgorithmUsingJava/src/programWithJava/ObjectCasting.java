package programWithJava;

class A {}

class C extends A {}

class D extends C {}


public class ObjectCasting {
    public static void main(String[] args) {
        D d = new D();
        A b = (C) d;

        /*
        
        In compilar time wil be check:
        i) D == c (same type).
        ii) D extends C or C extends D.

        In run time will be check:
        i) D == C (same type).
        or D extends C.

         */
    }
}
