package programWithJava;

class Thread5 extends Thread{
    public void run(){
        for(int i=1; i<=5; i++){
            System.out.println("\tFrom thread5 : i= "+i);
        }
        System.out.println("Exit From Thread5.");
    }
}
class Thread6 extends Thread{
    public void run(){
        for(int j=1; j<=5; j++){
            System.out.println("\tFrom thread6 : j= "+j);
        }
        System.out.println("Exit From Thread6.");
    }
}
class Thread7 extends Thread{
    public void run(){
        for(int k=1; k<=5; k++){
            System.out.println("\tFrom thread7 : "+k);
        }
        System.out.println("Exit From Thread7.");
    }
}
public class PriorityInThread {
    public static void main(String[] args) {
        Thread5  obj1= new Thread5();
        Thread6 obj2 = new Thread6();
        Thread7 obj3 = new Thread7();

        obj3.setPriority(Thread.MAX_PRIORITY);
        obj2.setPriority(obj1.getPriority()+1);
        obj1.setPriority(Thread.MIN_PRIORITY);

//        System.out.println("start thread 5");
          obj1.start();
//        System.out.println("start thread 6");
          obj2.start();
//        System.out.println("start thread 7");
          obj3.start();
//        System.out.println("End of main Thread.");
    }
}

