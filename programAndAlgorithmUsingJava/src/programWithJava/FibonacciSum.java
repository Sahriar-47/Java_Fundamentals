package programWithJava;

import java.util.Scanner;

public class FibonacciSum {
    int n;
    public FibonacciSum(int n){
        this.n = n;
    }
    //Vector<Integer> v = new Vector<>();
    //public Vector sum(){
    public int sum(){
        if(n<=1)
            return 0;
        int first=0,second=1,curTerm,sum=first+second;
//        v.addElement(first);
//        v.addElement(second);
        for(int i=3; i<=n; i++){
            curTerm = first+second;
            sum+=curTerm;
            //v.addElement(curTerm);
            first = second;
            second = curTerm;
        }
        //return v;
        return sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        FibonacciSum obj = new FibonacciSum(n);
        int ans = obj.sum();
        System.out.println("Sum of "+n+" fibonacci number: "+ans);
    }
}
