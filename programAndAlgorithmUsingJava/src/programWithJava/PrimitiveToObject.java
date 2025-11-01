package programWithJava;

import java.util.Scanner;
public class PrimitiveToObject {
    Integer objNum;
    public PrimitiveToObject(int priNUm) {
        this.objNum = priNUm;   // auto boxing;
    }
    public Integer getNum(){
        return objNum;
    }

    public static void main(String[] args) {
        Scanner uinput = new Scanner(System.in);
        int num = uinput.nextInt();
        PrimitiveToObject obj = new PrimitiveToObject(num);
        System.out.println("Obj number: " + obj.getNum());
    }
}
