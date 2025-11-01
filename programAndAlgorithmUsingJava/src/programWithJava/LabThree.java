package programWithJava;

import java.util.*;
class Lab{
    Scanner sc = new Scanner(System.in);
    long a = sc.nextLong();
    long b = a;
    public Long sumOfDigit(){
        Long sum = 0L;
        while(a != 0){
            sum += (a%10);
            a /= 10;
        }
        return sum;
    }
    public long reverse(){
        long ans = 0L;
        while(b != 0){
            ans = ans *10 +(b%10);
            b /= 10;
        }
        return ans;
    }
}
public class LabThree {
    public static void main(String[] args) {
        Lab obj = new Lab();

        System.out.println(obj.sumOfDigit());
        System.out.println(obj.reverse());
    }
}
