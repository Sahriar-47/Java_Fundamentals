package Oop;

class A{
    void dis1(){
        System.out.println("hsd");
    }
    void display(){
        System.out.println("sahriar");
        dis1();
    }
}
public class StaticMethod{
    public static void main(String[] args) {
        A obj = new A();
        obj.display();
    }
}
