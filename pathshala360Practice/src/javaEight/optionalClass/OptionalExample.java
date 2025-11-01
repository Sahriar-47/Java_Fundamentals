package javaEight.optionalClass;

import javax.swing.text.html.Option;
import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        String[] words = new String[15];
        Optional<String> checkNull = Optional.ofNullable(words[5]);

        if(checkNull.isPresent()) {
            System.out.println(words[5]);
        }
        else {
            System.out.println("word is null.");
        }

        words[2] = "test.";
        Optional<String> empty = Optional.empty();
        System.out.println(empty);
        Optional<String> value = Optional.of(words[2]);
        System.out.println(value);
        System.out.println(value.get());
        System.out.println(value.hashCode());
        System.out.println(value.isPresent());
    }
}
