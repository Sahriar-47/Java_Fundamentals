package CollectionsMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Copy {
    public static void main(String[] args) {
        List<String> l = new ArrayList<>();
        l.add("shoes");
        l.add("toys");
        l.add("horse");
        l.add("tiger");

        System.out.println("The original destination list is: ");
        for(int i=0; i<l.size(); i++) {
            System.out.print(l.get(i) + " ");
        }
        System.out.println();

        List<String> l2 = new ArrayList<>();
        l2.add("bat");
        l2.add("frog");
        l2.add("lion");

        Collections.copy(l, l2);
        System.out.println("The destination list after copying is: ");
        for(int i=0; i<l.size(); i++) {
            System.out.print(l.get(i) + " ");
        }
    }
}
