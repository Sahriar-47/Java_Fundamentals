package Oop;

public class SingletonTest {
    private static SingletonTest st = null;
    private SingletonTest(){
    }

    public static SingletonTest getSingletonTestObject() {
        if(st == null) {
            st = new SingletonTest();
        }
        return st;
    }
}


