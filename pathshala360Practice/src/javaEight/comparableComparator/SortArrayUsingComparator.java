package javaEight.comparableComparator;

import java.util.*;
import java.lang.*;

class Student2{
    int rollNO;
    String name;
    public Student2(int rollNO, String name){
        this.rollNO = rollNO;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNO=" + rollNO +
                ", name='" + name + '\'' +
                '}';
    }
}
class SortByRoll implements Comparator<Student2>{
    public int compare(Student2 a, Student2 b){
        return a.rollNO - b.rollNO;
    }
}

public class SortArrayUsingComparator {
    public static void main(String[] args) {
        Student2[] arr = {
                new Student2(404, "Leonardo"),
                new Student2(47, "sahriar"),
        };
        Arrays.sort(arr, new SortByRoll());
        for(int i=0; i<arr.length; i++)
            System.out.println(arr[i]);
    }
}
