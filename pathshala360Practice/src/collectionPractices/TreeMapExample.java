package collectionPractices;

import java.util.Map;
import java.util.TreeMap;

class Student {
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    private String name;
    private int age;
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    @Override
    public String toString() {
        return "name: "+ name + " age: "+age;
    }
}
public class TreeMapExample {
    public static void main(String[] args) {
        TreeMap<Integer, Student> stuMap = new TreeMap<>();

        stuMap.put(101, new Student("sahriar", 23));
        stuMap.put(102, new Student("AKA", 60));

        for(Map.Entry<Integer, Student> entry: stuMap.entrySet()) {
            System.out.println("id: "+entry.getKey()+" "+"name: "+entry.getValue());
        }
    }
}
