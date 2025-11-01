package programWithJava;

class Thread1 extends Thread{
    public void run(){
        for(int i=1; i<=5; i++){
            System.out.println("\tFrom thread1 : i= "+i);
        }
        System.out.println("Exit From Thread1.");
    }
}
class Thread2 extends Thread1{
    public void run(){
        for(int j=1; j<=5; j++){
            System.out.println("\tFrom thread2 : j= "+j);
        }
        System.out.println("Exit From Thread2.");
    }
}
public class MyThread{
    public static void main(String[] args) {
        Thread1  obj1= new Thread1();
        Thread2 obj2 = new Thread2();

        obj1.start();
        obj2.start();
    }
}
