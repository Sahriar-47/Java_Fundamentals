package javaEight.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalOperationExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "Reflection", "Collection", "Stream","Structure", "Sorting", "State"
        );
        System.out.println("\nforEach: ");
        names.forEach(System.out::println);

        List<String> sNames = names.stream()
                .filter(s-> s.startsWith("S"))
                .collect(Collectors.toList());

        System.out.println("\nString start with s");
        sNames.forEach(System.out::println);

        String concatenatedNames = names.stream().reduce(" ",
                (a, b) -> a+ " " + b);

        System.out.println("\nreudced :");
        System.out.println(concatenatedNames);

        long count = names.stream().count();
        System.out.println("\ncount: ");
        System.out.println(count);

        Optional<String> firstName = names.stream().findFirst();
        System.out.println("\nfind first: ");
        firstName.ifPresent(System.out::println);

        boolean allStringWithS = names.stream().allMatch(
                name -> name.startsWith("S")
        );

        System.out.println("\nallMatch: ");
        System.out.println(allStringWithS);

        boolean anyStartWithS = names.stream().anyMatch(
                name -> name.startsWith("S")
        );

        System.out.println("\nanyMatch");
        System.out.println(anyStartWithS);
    }
}
