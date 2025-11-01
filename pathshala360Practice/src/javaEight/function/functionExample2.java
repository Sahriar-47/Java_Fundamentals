package javaEight.function;
import java.util.function.Function;

class Person {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age;
    }
}
public class functionExample2 {
    public static void main(String[] args) {
        Function<Person, String> greet = p -> "Hello " + p.name;
        Person p = new Person("Sahriar", 22);
        System.out.println(greet.apply(p));
    }
}
