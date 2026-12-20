package streams.Basics.B04QueueAndStack;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * Queue: first in, first out, like a line at a shop.
 * Stack: last in, first out, like a pile of plates.
 * PriorityQueue: the smallest item always comes out first.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B04QueueAndStack {

    // 1. offer
    // Put the name at the back of the queue, then return the queue.
    // [Asha], Ravi -> [Asha, Ravi]
    //
    // Answer:
    // line.offer(name);
    // return line;
    static Queue<String> joinLine(Queue<String> line, String name) {
        // TODO: write your code
        line.offer(name);
        return null;
    }

    // 2. poll
    // Take out the first person and return the name. Return null if the queue is
    // empty.
    // [Asha, Ravi] -> Asha
    //
    // Answer:
    // return line.poll();
    static String serveNext(Queue<String> line) {
        // TODO: write your code

        return line.poll();
    }

    // 3. peek
    // Return the first person, but leave them in the queue.
    // [Asha, Ravi] -> Asha
    //
    // Answer:
    // return line.peek();
    static String whoIsNext(Queue<String> line) {
        // TODO: write your code
        return line.peek();
    }

    // 4. push
    // Put the plate on top of the stack, then return the stack. The top is shown
    // first.
    // [red], blue -> [blue, red]
    //
    // Answer:
    // plates.push(plate);
    // return plates;
    static Deque<String> addPlate(Deque<String> plates, String plate) {
        // TODO: write your code
        plates.push(plate);
        return plates;
    }

    // 5. pop
    // Take the top plate from the stack and return it.
    // [blue, red] -> blue
    //
    // Answer:
    // return plates.pop();
    static String takePlate(Deque<String> plates) {
        // TODO: write your code

        return plates.pop();
    }

    // 6. PriorityQueue
    // Put the numbers in a PriorityQueue, then take them out one by one into a
    // list. They come out smallest first.
    // [5, 1, 3] -> [1, 3, 5]
    //
    // Answer:
    // Queue<Integer> queue = new PriorityQueue<>(numbers);
    // List<Integer> result = new ArrayList<>();
    // while (!queue.isEmpty()) {
    //     result.add(queue.poll());
    // }
    // return result;
    static List<Integer> smallestFirst(List<Integer> numbers) {
        // TODO: write your code
        Queue<Integer> queue = new PriorityQueue<>(numbers);
        List<Integer> result = new ArrayList<>();
        while(!queue.isEmpty()){
            result.add(queue.poll());
        }

        return null;
    }

    public static void main(String[] args) {
        System.out.println("\n1. offer");
        Check.check("[Asha, Ravi]", String.valueOf(joinLine(new ArrayDeque<>(List.of("Asha")), "Ravi")));

        System.out.println("\n2. poll");
        Check.check(Arrays.asList("Asha", null),
                Arrays.asList(serveNext(new ArrayDeque<>(List.of("Asha", "Ravi"))), serveNext(new ArrayDeque<>())));

        System.out.println("\n3. peek");
        Queue<String> line = new ArrayDeque<>(List.of("Asha", "Ravi"));
        Check.check("Asha, still in line: [Asha, Ravi]", whoIsNext(line) + ", still in line: " + line);

        System.out.println("\n4. push");
        Check.check("[blue, red]", String.valueOf(addPlate(new ArrayDeque<>(List.of("red")), "blue")));

        System.out.println("\n5. pop");
        Check.check("blue", takePlate(new ArrayDeque<>(List.of("blue", "red"))));

        System.out.println("\n6. PriorityQueue");
        Check.check(List.of(1, 3, 5), smallestFirst(List.of(5, 1, 3)));
    }
}
