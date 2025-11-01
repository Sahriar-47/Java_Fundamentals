package programWithJava;

class Thread3 extends Thread{
    public void run(){
        for(int i=1; i<=5; i++){
            System.out.println("\tFrom thread1 : i= "+i);
        }
        System.out.println("Exit From Thread1.");
    }
}
class Thread4 extends Thread{
    public void run(){
        for(int j=1; j<=5; j++){
            System.out.println("\tFrom thread2 : j= "+j);
            //if(j == 1)
                try{
                    sleep(1000);
                }
            catch(Exception e){
                    
            }
        }
        System.out.println("Exit From Thread2.");
    }
}
public class ThreadMethod {
    public static void main(String[] args) {
        Thread3  obj1= new Thread3();
        Thread4 obj2 = new Thread4();

        obj1.start();
        obj2.start();
    }
}

