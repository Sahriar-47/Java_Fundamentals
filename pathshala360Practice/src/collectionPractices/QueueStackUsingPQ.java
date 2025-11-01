package collectionPractices;

import java.util.*;

class Element {
    int value;
    int order;
    Element(int value, int order) {
        this.value = value;
        this.order = order;
    }
}
public class QueueStackUsingPQ {
    public static void main(String[] args) {
       Queue<Element> queue = new PriorityQueue<>(
               Comparator.comparingInt(e -> e.order)
       );
       Queue<Element> stack = new PriorityQueue<>(
               (a, b) -> Integer.compare(b.order, a.order)
       );

       int[] nums = {5, 2, 8, 1};
       int counter = 0;
       for(int num: nums) {
           queue.add(new Element(num, counter));
           stack.add(new Element(num, counter));
           counter++;
       }

        System.out.println("queue : ");
       while(!queue.isEmpty()) {
           System.out.print(queue.poll().value + " ");
       }
        System.out.println();

        System.out.println("stack: ");
        while(!stack.isEmpty()) {
            System.out.print(stack.poll().value + " ");
        }
        System.out.println();
    }
}

