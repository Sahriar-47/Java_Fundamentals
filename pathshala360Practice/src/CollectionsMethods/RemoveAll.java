package CollectionsMethods;
import java.util.*;
public class RemoveAll {
    public static void main(String[] args) {
        Collection<Integer> hs = new HashSet<>();

        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(4);
        hs.add(5);

        System.out.println("Initial set hs: "+ hs);

        Collection<Integer> hs2 = new HashSet<>();
        hs2.add(1);
        hs2.add(2);
        hs2.add(3);
        System.out.println("hs2 set: "+ hs2);

        hs.removeAll(hs2);
        System.out.println("After remove hs2 set from hs set: "+ hs);

    }
}
