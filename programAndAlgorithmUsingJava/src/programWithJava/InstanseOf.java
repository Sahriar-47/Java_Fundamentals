package programWithJava;

class p{}
class ch1 extends p{}
class ch2 extends p{}
class ch3 extends p{}

public class InstanseOf {
    public static void main(String args[]){
        p obj = new ch2();

        if(obj instanceof ch1)
            System.out.println("c1");
        else if(obj instanceof ch2)
            System.out.println("c2");
        else if(obj instanceof ch3)
            System.out.println("c3");
    }
}
