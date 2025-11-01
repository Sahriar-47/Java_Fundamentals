package programWithJava;

public class Variable {

    private static int value=100; //static variable or class variable. Stored in non-heap area or method area. (initialize in static blocks)

    float f; // instance variable -->stored in heap area. (initialize in constructor)

    static { //static block.
        int v = 324; //local variable.
        System.out.println("hello");
    }

    {   // instance block.
        f=34.34f;
        System.out.println("for all constructor");
    }

    public Variable(){  //constructor.
        //instance block execute in all constructor.
        System.out.println("constructor");
    }

    public Variable(String s){  //constructor.
        //instance block execute in all constructor.
        System.out.println(s);
    }

    public static void main(String[] args){
        Variable v = new Variable();
        int a=123; //local variable -->stored in local variable array.(initialize in method)
    }
}
