package algorithmWithJava;
import java.util.Scanner;
public class FibonacciSeries {
    public static int fibo(int n){
        if(n<=1)
            return n;
        return fibo(n-1)+fibo(n-2);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int term = sc.nextInt();

        for(int i=0; i<=term; i++){
            System.out.print(fibo(i)+" ");
        }
    }
}
