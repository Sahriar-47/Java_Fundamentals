package programWithJava;

public class Method {

    static int a;
    int b;

//    We can't write any logical code in class like this.
//    We need to create method or blocks.
//    if (a==0){
//        System.out.println("YES");
//    }

    static{     //we have to write like this.
        a=10;
        if(a==10){
            System.out.println("yes");
        }
    }

    public static void main(String[] args){
        sm();
        Method m = new Method();
        m.im();

    }

    public static void sm(){    //Static Method
        // we can directly access Static Method without creating Object.
        System.out.println("simple static method");

//        In Static context we can't directly access non-Static context, Only we can access Static context.
//        we need to create object.
//        but we can access static context in non-static area.
    }

    public void im(){   //Instance Method
        // we need to create Objecct for accessing Instance Method.
        System.out.println("simple instance method");
    }
}
