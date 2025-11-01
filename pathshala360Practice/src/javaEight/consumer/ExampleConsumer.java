package javaEight.consumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ExampleConsumer {
    public static void main(String[] args) {
        Consumer<Integer> consumer = i -> System.out.println(i);
        consumer.accept(10);

        List<Integer> li = new ArrayList<>();
        li.add(10);
        li.add(20);
        li.add(30);

        Consumer<List<Integer>> modify = list -> {
            for(int i=0; i<list.size(); i++){
                list.set(i, list.get(i)*2);
            }
        };

        Consumer<List<Integer>> dispList = list -> list.forEach(a -> System.out.print(a+" "));

        modify.accept(li);
        dispList.accept(li);
        System.out.println();
        modify.andThen(dispList).accept(li);
    }
}
