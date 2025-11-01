package Generics;

public class ClassA<T> {
    T object;
    public ClassA(T object){
        this.object = object;
    }
    public T getObject(){
        return object;
    }

    public static void main(String[] args) {
        ClassA<String> classA = new ClassA<String>("Hello");
        System.out.println(classA.getObject());

        ClassA<Integer> classA1 = new ClassA<Integer>(15);
        System.out.println(classA1.getObject());
    }
}
