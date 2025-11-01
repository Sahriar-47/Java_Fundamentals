package programWithJava;

import java.util.Scanner;
public class SwapTwoNumber{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();

         b=a+b;
         a=b-a;
         b=b-a;
        System.out.println("A= "+a);
        System.out.println("B= "+b);
    }
}
