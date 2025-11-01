package Generics;

import java.util.ArrayList;

public class ClassB<T, U> {
    T object1;
    U object2;
    public ClassB(T object1, U object2){
        this.object1 = object1;
        this.object2 = object2;
    }

    public void print(){
        System.out.println(object1);
        System.out.println(object2);
    }

    public static void main(String[] args) {
        ClassB<String, Integer> classB = new ClassB<>("hello", 15);
        classB.print();
    }
}
