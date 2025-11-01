package CollectionsMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class BinarySearch {
    public static void main(String[] args) {
        List<String> l = new ArrayList<>();
        l.add("shoes");
        l.add("toys");
        Collections.addAll(l, "fruits", "bat", "ball");
        Collections.sort(l);

        System.out.println("the index of fruits is: " + Collections.binarySearch(l, "fruits"));
        System.out.println("the index of toys is: " + Collections.binarySearch(l, "toys"));
        System.out.println("the index of dog is: " + Collections.binarySearch(l, "dog"));
    }
}