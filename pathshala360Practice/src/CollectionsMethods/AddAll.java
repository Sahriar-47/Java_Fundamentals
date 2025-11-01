package CollectionsMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AddAll {
    public static void main(String[] args) {
        List<String> l = new ArrayList<>();
        l.add("shoes");
        l.add("toys");

        Collections.addAll(l, "fruits", "bat", "ball");

        for(int i=0; i<l.size(); i++) {
            System.out.print(l.get(i) + " ");
        }
    }
}
