package programWithJava;

import java.util.Scanner;

public class NumericStringToPrimitive {
    Scanner sc = new Scanner(System.in);
    String str = sc.next();
    int num = sc.nextInt();
       int priNum = Integer.parseInt(str);
       String s = Integer.toString(num);


    public static void main(String[] args){
        NumericStringToPrimitive obj = new NumericStringToPrimitive();
        //int num = obj.getNum();
        System.out.println(+obj.priNum*2);
        System.out.println(obj.s);
    }
}
