package streams.Basics.B11StreamFinalSteps;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * A final step (terminal operation) starts the stream and gives the result.
 * A stream can be used only once.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B11StreamFinalSteps {

    // 1. forEach
    // Print every name on its own line.
    //
    // Answer:
    // names.stream().forEach(name -> System.out.println(name));
    static void printAll(List<String> names) {
        // TODO: write your code
        names.stream().forEach(name -> System.out.println(name));
    }

    // 2. toList
    // Add 1 to every number and collect the results into a List.
    // [4, 7, 2] -> [5, 8, 3]
    //
    // Answer:
    // return numbers.stream().map(n -> n + 1).toList();
    static List<Integer> addOne(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().map(n -> n + 1).toList();
    }

    // 3. reduce
    // Add up all the numbers. The sum of an empty list is 0.
    // [4, 7, 2] -> 13
    //
    // Answer:
    // return numbers.stream().reduce(0, (a, b) -> a + b);
    static int sum(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().reduce(0, (a, b) -> a + b);
    }

    // 4. count
    // Count the numbers above the limit.
    // [4, 7, 2], 3 -> 2
    //
    // Answer:
    // return numbers.stream().filter(n -> n > limit).count();
    static long countBiggerThan(List<Integer> numbers, int limit) {
        // TODO: write your code
        return numbers.stream().filter(n -> n > limit).count();
    }

    // 5. min
    // Find the smallest number. Return an empty Optional for an empty list.
    // [4, 7, 2] -> Optional[2]
    //
    // Answer:
    // return numbers.stream().min(Comparator.naturalOrder());
    static Optional<Integer> smallest(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().min(Comparator.naturalOrder());
    }

    // 6. max
    // Find the longest word. Return an empty Optional for an empty list.
    // [fig, banana, kiwi] -> Optional[banana]
    //
    // Answer:
    // return words.stream().max(Comparator.comparingInt(String::length));
    static Optional<String> longestWord(List<String> words) {
        // TODO: write your code
        return words.stream().max(Comparator.comparingInt(String::length));
    }

    // 7. anyMatch
    // Did at least one person get less than 40?
    // [90, 35, 60] -> true
    //
    // Answer:
    // return marks.stream().anyMatch(m -> m < 40);
    static boolean anyoneFailed(List<Integer> marks) {
        // TODO: write your code
        return marks.stream()
                    .anyMatch(m -> m < 40);
    }

    // 8. allMatch
    // Did everyone get 40 or more?
    // [90, 60] -> true
    //
    // Answer:
    // return marks.stream().allMatch(m -> m >= 40);
    static boolean everyonePassed(List<Integer> marks) {
        // TODO: write your code
        return marks.stream().allMatch(m -> m >= 40);
    }

    // 9. noneMatch
    // Are there no negative numbers?
    // [4, 7] -> true
    //
    // Answer:
    // return numbers.stream().noneMatch(n -> n < 0);
    static boolean noNegatives(List<Integer> numbers) {
        // TODO: write your code
        return false;
    }

    // 10. findFirst
    // Find the first number above the limit. Return an empty Optional if there is
    // none.
    // [4, 7, 9], 5 -> Optional[7]
    //
    // Answer:
    // return numbers.stream().filter(n -> n > limit).findFirst();
    static Optional<Integer> firstBiggerThan(List<Integer> numbers, int limit) {
        // TODO: write your code
        return numbers.stream().filter(n -> n > limit).findFirst();
    }

    public static void main(String[] args) {
        System.out.println("\n1. forEach");
        System.out.println("should print: Asha, then Ravi");
        printAll(List.of("Asha", "Ravi"));

        System.out.println("\n2. toList");
        Check.check(List.of(5, 8, 3), addOne(List.of(4, 7, 2)));

        System.out.println("\n3. reduce");
        Check.check(13, sum(List.of(4, 7, 2)));

        System.out.println("\n4. count");
        Check.check(2L, countBiggerThan(List.of(4, 7, 2), 3));

        System.out.println("\n5. min");
        Check.check(Optional.of(2), smallest(List.of(4, 7, 2)));
        Check.check(Optional.empty(), smallest(List.of()));

        System.out.println("\n6. max");
        Check.check(Optional.of("banana"), longestWord(List.of("fig", "banana", "kiwi")));

        System.out.println("\n7. anyMatch");
        Check.check(List.of(true, false), List.of(anyoneFailed(List.of(90, 35, 60)), anyoneFailed(List.of(90, 60))));

        System.out.println("\n8. allMatch");
        Check.check(List.of(true, false), List.of(everyonePassed(List.of(90, 60)), everyonePassed(List.of(90, 35))));

        System.out.println("\n9. noneMatch");
        Check.check(List.of(true, false), List.of(noNegatives(List.of(4, 7)), noNegatives(List.of(4, -7))));

        System.out.println("\n10. findFirst");
        Check.check(Optional.of(7), firstBiggerThan(List.of(4, 7, 9), 5));
        Check.check(Optional.empty(), firstBiggerThan(List.of(4, 7, 9), 50));
    }
}
