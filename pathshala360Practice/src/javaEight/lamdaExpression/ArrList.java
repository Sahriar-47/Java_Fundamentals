package javaEight.lamdaExpression;

import java.util.ArrayList;
import java.util.List;

public class ArrList {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println("All element of List:");
        list.forEach(n -> System.out.println(n));

        System.out.println("Even elenments:");
        list.forEach(n -> {
            if(n%2 == 0) {
                System.out.println(n);
            }
        });
    }
}
