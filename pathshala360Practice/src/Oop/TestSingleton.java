package Oop;

import Oop.SingletonTest;

public class TestSingleton {
    public static void main(String[] args) {
        SingletonTest st = SingletonTest.getSingletonTestObject();
        SingletonTest st2 = SingletonTest.getSingletonTestObject();

        if(st == st2)
            System.out.println("yes");
        else
            System.out.println("no");

    }
}