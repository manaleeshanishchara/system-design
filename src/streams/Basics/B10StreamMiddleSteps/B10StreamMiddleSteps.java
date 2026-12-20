package streams.Basics.B10StreamMiddleSteps;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * Middle steps (intermediate operations) take a stream and return a new
 * stream, so you can chain them. Nothing runs until there is a final step,
 * like toList().
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B10StreamMiddleSteps {

    // 1. filter
    // Keep only the numbers above the limit.
    // [5, 2, 8, 1], 4 -> [5, 8]
    //
    // Answer:
    // return numbers.stream().filter(n -> n > limit).toList();
    static List<Integer> biggerThan(List<Integer> numbers, int limit) {
        // TODO: write your code
        return numbers.stream().filter(n -> n > limit).toList();
    }

    // 2. map
    // Change every name to upper case.
    // [Asha, Ravi] -> [ASHA, RAVI]
    //
    // Answer:
    // return names.stream().map(String::toUpperCase).toList();
    static List<String> toUpperCase(List<String> names) {
        // TODO: write your code
        return names.stream().map(String::toUpperCase).toList();
    }

    // 3. flatMap
    // Turn the list of teams into one list of players.
    // [[Asha, Ravi], [Diya]] -> [Asha, Ravi, Diya]
    //
    // Answer:
    // return teams.stream().flatMap(List::stream).toList();
    static List<String> allPlayers(List<List<String>> teams) {
        // TODO: write your code
        return teams.stream().flatMap(List::stream).toList();
    }

    // 4. distinct
    // Remove the repeated numbers.
    // [5, 2, 5, 1, 2] -> [5, 2, 1]
    //
    // Answer:
    // return numbers.stream().distinct().toList();
    static List<Integer> withoutRepeats(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().distinct().toList();
    }

    // 5. sorted
    // Sort the numbers from smallest to largest.
    // [5, 2, 8] -> [2, 5, 8]
    //
    // Answer:
    // return numbers.stream().sorted().toList();
    static List<Integer> inOrder(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().sorted().toList();
    }

    // 6. limit
    // Keep only the first few numbers.
    // [5, 2, 8, 1], 2 -> [5, 2]
    //
    // Answer:
    // return numbers.stream().limit(count).toList();
    static List<Integer> firstFew(List<Integer> numbers, int count) {
        // TODO: write your code
        return numbers.stream().limit(count).toList();
    }

    // 7. skip
    // Leave out the first few numbers.
    // [5, 2, 8, 1], 2 -> [8, 1]
    //
    // Answer:
    // return numbers.stream().skip(count).toList();
    static List<Integer> withoutFirst(List<Integer> numbers, int count) {
        // TODO: write your code
        return numbers.stream().skip(count).toList();
    }
 
    // 8. takeWhile
    // Keep numbers until the first one that is 5 or more, then stop. Unlike
    // filter, it does not look at the rest.
    // [1, 2, 9, 3] -> [1, 2]
    //
    // Answer:
    // return numbers.stream().takeWhile(n -> n < 5).toList();
    static List<Integer> untilBig(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().takeWhile(n -> n < 5).toList();
    }

    // 9. dropWhile
    // Leave out numbers until the first one that is 5 or more, then keep
    // everything after that.
    // [1, 2, 9, 3] -> [9, 3]
    //
    // Answer:
    // return numbers.stream().dropWhile(n -> n < 5).toList();
    static List<Integer> fromFirstBig(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().dropWhile(n -> n < 5).toList();
    }

    public static void main(String[] args) {
        System.out.println("\n1. filter");
        Check.check(List.of(5, 8), biggerThan(List.of(5, 2, 8, 1), 4));

        System.out.println("\n2. map");
        Check.check(List.of("ASHA", "RAVI"), toUpperCase(List.of("Asha", "Ravi")));

        System.out.println("\n3. flatMap");
        Check.check(List.of("Asha", "Ravi", "Diya"), allPlayers(List.of(List.of("Asha", "Ravi"), List.of("Diya"))));

        System.out.println("\n4. distinct");
        Check.check(List.of(5, 2, 1), withoutRepeats(List.of(5, 2, 5, 1, 2)));

        System.out.println("\n5. sorted");
        Check.check(List.of(2, 5, 8), inOrder(List.of(5, 2, 8)));

        System.out.println("\n6. limit");
        Check.check(List.of(5, 2), firstFew(List.of(5, 2, 8, 1), 2));

        System.out.println("\n7. skip");
        Check.check(List.of(8, 1), withoutFirst(List.of(5, 2, 8, 1), 2));

        System.out.println("\n8. takeWhile");
        Check.check(List.of(1, 2), untilBig(List.of(1, 2, 9, 3)));

        System.out.println("\n9. dropWhile");
        Check.check(List.of(9, 3), fromFirstBig(List.of(1, 2, 9, 3)));
    }
}
