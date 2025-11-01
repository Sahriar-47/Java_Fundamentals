package programWithJava;

interface Sahriar{
    void lab();
}
interface Person{
    void lab5();
}
 abstract class Child implements Person,Sahriar{
    public void lab6(){
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Child obj = new Child() {
            @Override
            public void lab5() {

            }

            @Override
            public void lab() {

            }
        };
    }
}
