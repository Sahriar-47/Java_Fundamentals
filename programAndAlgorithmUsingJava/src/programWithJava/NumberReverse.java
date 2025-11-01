package programWithJava;

import java.util.Scanner;

public class NumberReverse {
    int number;
    public NumberReverse(int number){
        this.number= number;
    }
    public int reverse(){
        int num = 0;
        int temp = number;
        while(temp != 0){
            int digit = temp % 10;
            num = num * 10 + digit;
            temp /= 10;
        }
        return num;
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int uinput = sc.nextInt();
        NumberReverse obj = new NumberReverse(uinput);
        int reversed = obj.reverse();
        System.out.println("Reverse the number: " +reversed);
    }
}
