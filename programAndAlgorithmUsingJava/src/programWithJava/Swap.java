package programWithJava;

public class Swap {
    public static void main(String args[]){
        System.out.println("Before swaping :");
        int a=5, b=6;
        int c=a;
        System.out.println("a = " +a);
        System.out.println("b = "+b);

        a=a+b;
        b=a-b;
        a=a-c;

        System.out.println("After swaping:");
        System.out.println("a = " +a);
        System.out.println("b = " +b);

    }
}
