package programWithJava;

import java.util.Scanner;
public class CelciusFurrenhite {
    public static void main(String args[]){

        System.out.println("choose the value to convert:");
        Scanner sc = new Scanner(System.in);
        float value= sc.nextFloat();
        System.out.print("choose 1 for convert to celcius OR choose 2 for convert to furrenhite:");
        int flag = sc.nextInt();
        switch (flag)
        {
            case 1:
            {
                float celcius = ((value-32)*5)/9;
                System.out.print("Celcius temp: is = ");
                System.out.println(+celcius);
                break;
            }
            case 2:
            {
                float furrenhite= (9*value+160)/5;
                System.out.print("Furrenhite temp: is = ");
                System.out.println(+furrenhite);
                break;
            }
        }
    }
}
