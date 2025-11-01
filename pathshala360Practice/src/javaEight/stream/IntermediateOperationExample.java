package javaEight.stream;

import java.util.*;
import java.util.stream.Collectors;

public class IntermediateOperationExample {
    public static void main(String[] args) {
        List<List<String>> lol = Arrays.asList(
                Arrays.asList("Relection", "Collection", "Stream"),
                Arrays.asList("Structure", "State", "Flow"),
                Arrays.asList("Sorting", "Mapping", "Reduction", "Stream")
        );

        Set<String> intermediateResult = new HashSet<>();
        List<String> res = lol.stream()
                .flatMap(List::stream)
                .filter(s-> s.startsWith("S"))
                .map(String::toUpperCase)
                .distinct()
                .peek(s-> intermediateResult.add(s))
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Intermediate Operation Example");
        intermediateResult.forEach(System.out::println);
        System.out.println("final result");
        res.forEach(System.out::println);
    }
}
