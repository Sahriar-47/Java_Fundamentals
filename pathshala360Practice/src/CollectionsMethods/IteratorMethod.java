package CollectionsMethods;
import java.util.*;
public class IteratorMethod {
    public static void main(String[] args) {
        Collection<String> l = new LinkedList<>();

        l.add("arm");
        l.add("shoulder");
        l.add("eyes");

        Iterator<String> it = l.iterator();
        while(it.hasNext()) {
            System.out.print(it.next() + " ");
        }
    }
}
