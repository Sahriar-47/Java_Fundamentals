package Oop;

class ObjectCreation {
    String str = "Sahriar Ahmad";

    public static void main(String[] args) {
        try{
            Class<?> c = Class.forName("Oop.ObjectCreation");
            ObjectCreation obj = (ObjectCreation) c.getDeclaredConstructor().newInstance();
            System.out.println(obj.str);
        }
        catch (ClassNotFoundException e){
            e.printStackTrace();
        }
        catch (NoSuchMethodException e){
            e.printStackTrace();
        }
        catch (IllegalAccessException e){
            e.printStackTrace();
        }
        catch (InstantiationException e){
            e.printStackTrace();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
