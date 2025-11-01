package Oop;

public class ObjectWithClone implements Cloneable{
    @Override
    protected Object clone() throws CloneNotSupportedException{
        return super.clone();
    }

    String name = "Sahriar Ahmad";

    public static void main(String[] args) {
        ObjectWithClone obj = new ObjectWithClone();
        try{
            ObjectWithClone obj2 = (ObjectWithClone) obj.clone();
            System.out.println(obj2.name);
        }
        catch (CloneNotSupportedException e){
            e.printStackTrace();
        }
    }
}
