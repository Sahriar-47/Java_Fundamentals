package programWithJava;

class Shape{
    void draw(){
        System.out.println("draw shape");
    }
}
class Circle extends Shape{
    void draw(){
        System.out.println("draw circle");
    }
}
class Square extends Shape{
    void draw(){
        System.out.println("draw square");
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
        Shape s1 = new Circle();
        Shape s2 = new Square();
        s1.draw();
        s2.draw();
    }
}
