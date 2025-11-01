package programWithJava;

class Lab4{
    public void result(){
        System.out.println("execute:");
    }
    public void result(int x,int y){
        System.out.println(x*y);
    }
    public void result(int x,int y,int z){
        System.out.println(x+y+z);
    }
}
public class MethodOverloading {
    public static void main(String[] args) {
        Lab4 obj = new Lab4();
        obj.result();
        obj.result(5,6);
        obj.result(5,6,7);
    }
}
