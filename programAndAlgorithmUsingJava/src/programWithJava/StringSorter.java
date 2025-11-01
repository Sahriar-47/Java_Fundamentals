package programWithJava;

import java.util.Arrays;
import java.util.Scanner;

public class StringSorter {
    String s;
    public StringSorter(String s){
        this.s = s;
    }
    public String sorted(){
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        String str = new String(arr);
        return str;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String fStr = sc.next();
        StringSorter obj = new StringSorter(fStr);
        System.out.println(obj.sorted());
    }
}
