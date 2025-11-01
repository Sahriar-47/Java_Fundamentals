package programWithJava;

//import java.io.*;
//import java.util.*;
class Thread8 implements Runnable{
    public void run(){
        for(int i=1; i<=5; i++){
            System.out.println("\tThread8: "+i);
        }
        System.out.println("End of Thread8.");
    }
}
class Thread9 implements Runnable{
    public void run(){
        for(int j=1; j<=5; j++){
            System.out.println("\tThread9: "+j);
        }
        System.out.println("End of Thread9");
    }
}
public class ThreadUsingRunnable {
    public static void main(String[] args){
        Thread8 obj = new Thread8();
        Thread9 obj1 = new Thread9();

        Thread obj2 = new Thread(obj);
        Thread obj3 = new Thread(obj1);

        obj2.start();
        obj3.start();
        System.out.println("End of main Thread");
    }
}
