package CollectionsMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Vector;

public class Disjoint {
    public static void main(String[] args) {
        List<String> l = new ArrayList<>();
        l.add("shoes");
        l.add("toys");
        l.add("horse");
        l.add("tiger");

        List<String> l2 = new ArrayList<>();
        l2.add("bat");
        l2.add("frog");
        l2.add("lion");

        System.out.println(Collections.disjoint(l, l2));
    }
}
