package streams.Basics.B07Comparator;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * Comparator tells Java how to order two items. You give it to sorted, min,
 * max, List.sort and PriorityQueue. Use stream().sorted(...) in each answer.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B07Comparator {

    // 1. naturalOrder
    // Sort the numbers from smallest to largest.
    // [5, 1, 3] -> [1, 3, 5]
    //
    // Answer:
    // return numbers.stream().sorted(Comparator.naturalOrder()).toList();
    static List<Integer> smallToLarge(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().sorted(Comparator.naturalOrder()).toList();
    }

    // 2. reverseOrder
    // Sort the numbers from largest to smallest.
    // [5, 1, 3] -> [5, 3, 1]
    //
    // Answer:
    // return numbers.stream().sorted(Comparator.reverseOrder()).toList();
    static List<Integer> largeToSmall(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().sorted(Comparator.reverseOrder()).toList();
    }

    // 3. comparing
    // Sort the employees by name, then return only the names.
    //
    // Answer:
    // return employees.stream()
    //         .sorted(Comparator.comparing(Employee::name))
    //         .map(Employee::name)
    //         .toList();
    static List<String> namesAToZ(List<Employee> employees) {
        // TODO: write your code
        return employees.stream()
                .sorted(Comparator.comparing(Employee::name))
                .map(Employee::name)
                .toList();
    }

    // 4. comparingInt
    // Sort the words by their length, shortest first.
    // [banana, fig, kiwi] -> [fig, kiwi, banana]
    //
    // Answer:
    // return words.stream().sorted(Comparator.comparingInt(String::length)).toList();
    static List<String> shortestFirst(List<String> words) {
        // TODO: write your code
        return words.stream().sorted(Comparator.comparingInt(String::length)).toList();
    }

    // 5. reversed
    // Sort the words by their length, longest first.
    // [fig, banana, kiwi] -> [banana, kiwi, fig]
    //
    // Answer:
    // return words.stream().sorted(Comparator.comparingInt(String::length).reversed()).toList();
    static List<String> longestFirst(List<String> words) {
        // TODO: write your code
        return words.stream().sorted(Comparator.comparingInt(String::length).reversed()).toList();
    }

    // 6. thenComparing
    // Sort the words by their length. If two words have the same length, put them
    // in A to Z order.
    // [pear, fig, kiwi] -> [fig, kiwi, pear]
    //
    // Answer:
    // return words.stream()
    //         .sorted(Comparator.comparingInt(String::length)
    //                 .thenComparing(Comparator.naturalOrder()))
    //         .toList();
    static List<String> shortestThenAToZ(List<String> words) {
        // TODO: write your code
        return words.stream()
                .sorted(Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .toList();
    }

    public static void main(String[] args) {
        System.out.println("\n1. naturalOrder");
        Check.check(List.of(1, 3, 5), smallToLarge(List.of(5, 1, 3)));

        System.out.println("\n2. reverseOrder");
        Check.check(List.of(5, 3, 1), largeToSmall(List.of(5, 1, 3)));

        System.out.println("\n3. comparing");
        Check.check(List.of("Balvant", "Dolee", "Manalee", "Meena", "Parth", "Reema"), namesAToZ(Employee.sample()));

        System.out.println("\n4. comparingInt");
        Check.check(List.of("fig", "kiwi", "banana"), shortestFirst(List.of("banana", "fig", "kiwi")));

        System.out.println("\n5. reversed");
        Check.check(List.of("banana", "kiwi", "fig"), longestFirst(List.of("fig", "banana", "kiwi")));

        System.out.println("\n6. thenComparing");
        Check.check(List.of("fig", "kiwi", "pear"), shortestThenAToZ(List.of("pear", "fig", "kiwi")));
    }
}
