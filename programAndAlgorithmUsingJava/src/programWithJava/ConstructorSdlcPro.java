package programWithJava;

public class ConstructorSdlcPro {
    static class Student{
        private int id;
        private String name;
        private float cgpa;

        public Student() {
        }

        public Student (Student s){
            this.id=s.getId();
            this.name=s.getName();
            this.cgpa=s.getCgpa();
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {

            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public float getCgpa() {
            return cgpa;
        }

        public void setCgpa(float cgpa) {
            this.cgpa = cgpa;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", cgpa=" + cgpa +
                    '}';
        }
    }

    public static void main(String[] args){
        Student s1= new Student();
        s1.setId(121);
        s1.setName("algorithmWithJava");
        s1.setCgpa(3.5f);


        //Copy constructor.
        Student s2 = new Student(s1);
        System.out.println(s1);
        System.out.println(s2);
    }
}
