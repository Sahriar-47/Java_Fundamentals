package programWithJava;

import java.util.Scanner;
public class sum{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number 1:");
        int a=sc.nextInt();
////        boolean b = sc.hasNextInt();
////        System.out.println(b);
        System.out.println("enter number 2:");
        float b=sc.nextFloat();
        //int sum= a+b;
        System.out.println(+a);
        System.out.print(+b);
    }
}
