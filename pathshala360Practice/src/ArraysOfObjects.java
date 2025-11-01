class Student{
    public int rollNO;
    public String name;
    Student(int rollNO, String name){
        this.rollNO = rollNO;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNO=" + rollNO +
                ", name='" + name + '\'' +
                '}';
    }
}
public class ArraysOfObjects {
    public static void main(String[] args) {
        Student[] arr = new Student[4];
        arr[0] = new Student(47, "sahriar");
        arr[1] = new Student(15, "rajon");
        arr[2] = new Student(34, "rahat");
        arr[3] = new Student(18, "kuldip");

        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
