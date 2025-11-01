package Generics;

import java.util.Arrays;

public class CodeReuseabilityOfGeneric {
    public static <T extends Comparable<T>> void sortGenerics(T[] arr) {
        Arrays.sort(arr);
        for(T val: arr) {
            System.out.print(val+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Integer[] integers = {8,2,1,6,9,5,3};
        Character[] characters = {'s', 'a', 'h', 'r', 'i', 'a', 'r'};
        String[] strings = {"person1", "person2", "person3"};

        System.out.print("Sorted integer array: ");
        sortGenerics(integers);
        System.out.print("Sorted character array: ");
        sortGenerics(characters);
        System.out.print("Sorted string array: ");
        sortGenerics(strings);
    }
}
