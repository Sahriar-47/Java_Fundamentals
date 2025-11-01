package programWithJava;

class myemployee{
    private int id;
    private String name;

    public void setId(int i)
    {
        this.id=i;
    }
    public void setName(String n)
    {
        this.name=n;
    }
    public int getId()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
}
    public class PrivateAccessModifier {
    public static void main(String[] args)
    {
        myemployee emp= new myemployee();
        emp.setName("algorithmWithJava");
        emp.setId(22047);
        System.out.println(emp.getId());
        System.out.println(emp.getName());
    }
}
