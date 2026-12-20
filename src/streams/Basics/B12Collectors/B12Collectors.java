package streams.Basics.B12Collectors;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * Collectors go inside collect(...). They gather the items into a Set, a Map,
 * a String or a number.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B12Collectors {

    // 1. toSet
    // Collect the numbers into a Set, so the repeats are removed.
    // [3, 1, 3, 2] -> [1, 2, 3]
    //
    // Answer:
    // return numbers.stream().collect(Collectors.toSet());
    static Set<Integer> uniqueNumbers(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream().collect(Collectors.toSet());
    }

    // 2. toMap
    // Make a map from each word to its length. No word is repeated.
    // [tea, milk] -> {milk=4, tea=3}
    //
    // Answer:
    // return words.stream()
    // .collect(Collectors.toMap(word -> word, word -> word.length()));
    static Map<String, Integer> wordLengths(List<String> words) {
        // TODO: write your code
        return words.stream().collect(Collectors.toMap(word -> word, word -> word.length()));
    }

    // 3. toMap with a merge function
    // Count each word with toMap. The third argument says how to combine the
    // values when a word is repeated.
    // [tea, milk, tea] -> {milk=1, tea=2}
    //
    // Answer:
    // return words.stream()
    // .collect(Collectors.toMap(word -> word, word -> 1, (a, b) -> a + b));
    static Map<String, Integer> countWithToMap(List<String> words) {
        // TODO: write your code
        return words.stream()
                    .collect(
                        Collectors.toMap(
                            word -> word, word -> 1, (a, b) -> a+b 
                        )
                    );
    }

    // 4. joining
    // Join the names with a comma and a space, inside square brackets.
    // [Asha, Ravi] -> "[Asha, Ravi]"
    //
    // Answer:
    // return names.stream().collect(Collectors.joining(", ", "[", "]"));
    static String joinNames(List<String> names) {
        // TODO: write your code
        return names.stream().collect(Collectors.joining(", ", "[","]"));
    }

    // 5. groupingBy
    // Group the words by their length.
    // [tea, milk, egg] -> {3=[tea, egg], 4=[milk]}
    //
    // Answer:
    // return words.stream().collect(Collectors.groupingBy(String::length));
    static Map<Integer, List<String>> groupByLength(List<String> words) {
        // TODO: write your code
        return words.stream().collect(Collectors.groupingBy(String::length));
    }

    // 6. groupingBy that keeps the order
    // Group the words by their first letter. Keep the groups in the order they
    // first appear.
    // [tea, milk, toast] -> {t=[tea, toast], m=[milk]}
    //
    // Answer:
    // return words.stream()
    // .collect(Collectors.groupingBy(
    // word -> word.charAt(0),
    // LinkedHashMap::new,
    // Collectors.toList()));
    static Map<Character, List<String>> groupInOrder(List<String> words) {
        // TODO: write your code
        return null;
    }

    // 7. counting
    // Count how many times each number appears.
    // [1, 2, 2] -> {1=1, 2=2}
    //
    // Answer:
    // return numbers.stream()
    // .collect(Collectors.groupingBy(n -> n, Collectors.counting()));
    static Map<Integer, Long> countNumbers(List<Integer> numbers) {
        // TODO: write your code
        return numbers.stream()
                      .collect(
                        Collectors.groupingBy(n->n , Collectors.counting())
                      );
    }

    // 8. mapping
    // Group the employees by department, but keep only their names.
    //
    // Answer:
    // return employees.stream()
    // .collect(Collectors.groupingBy(
    // Employee::department,
    // Collectors.mapping(Employee::name, Collectors.toList())));
    static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
        // TODO: write your code
        return employees.stream()
                        .collect(
                            Collectors.groupingBy(
                                Employee::department,
                                Collectors.mapping(Employee::name, Collectors.toList())
                            )
                        );
    }

    // 9. partitioningBy
    // Split the marks into two groups: true for 40 or more, false for the rest.
    // [90, 35, 60] -> {false=[35], true=[90, 60]}
    //
    // Answer:
    // return marks.stream().collect(Collectors.partitioningBy(m -> m >= 40));
    static Map<Boolean, List<Integer>> passedAndFailed(List<Integer> marks) {
        // TODO: write your code
        return null;
    }

    // 10. summingInt
    // Add up the lengths of all the words.
    // [tea, milk] -> 7
    //
    // Answer:
    // return words.stream().collect(Collectors.summingInt(String::length));
    static int totalLetters(List<String> words) {
        // TODO: write your code
        return words.stream().collect(Collectors.summingInt(String::length));
    }

    // 11. averagingInt
    // Find the average length of the words.
    // [tea, milk] -> 3.5
    //
    // Answer:
    // return words.stream().collect(Collectors.averagingInt(String::length));
    static double averageLength(List<String> words) {
        // TODO: write your code
        return words.stream().collect(Collectors.averagingDouble(String::length));
    }

    public static void main(String[] args) {
        System.out.println("\n1. toSet");
        Check.check(Set.of(1, 2, 3), uniqueNumbers(List.of(3, 1, 3, 2)));

        System.out.println("\n2. toMap");
        Check.check(Map.of("tea", 3, "milk", 4), wordLengths(List.of("tea", "milk")));

        System.out.println("\n3. toMap with a merge function");
        Check.check(Map.of("tea", 2, "milk", 1), countWithToMap(List.of("tea", "milk", "tea")));

        System.out.println("\n4. joining");
        Check.check("[Asha, Ravi]", joinNames(List.of("Asha", "Ravi")));

        System.out.println("\n5. groupingBy");
        Check.check(Map.of(3, List.of("tea", "egg"), 4, List.of("milk")), groupByLength(List.of("tea", "milk", "egg")));

        System.out.println("\n6. groupingBy that keeps the order");
        Check.check("{t=[tea, toast], m=[milk]}", String.valueOf(groupInOrder(List.of("tea", "milk", "toast"))));

        System.out.println("\n7. counting");
        Check.check(Map.of(1, 1L, 2, 2L), countNumbers(List.of(1, 2, 2)));

        System.out.println("\n8. mapping");
        Check.check(
                Map.of("IT", List.of("Manalee", "Parth", "Meena"), "HR", List.of("Dolee", "Balvant"),
                        "Legal", List.of("Reema")),
                namesByDepartment(Employee.sample()));

        System.out.println("\n9. partitioningBy");
        Check.check(Map.of(true, List.of(90, 60), false, List.of(35)), passedAndFailed(List.of(90, 35, 60)));

        System.out.println("\n10. summingInt");
        Check.check(7, totalLetters(List.of("tea", "milk")));

        System.out.println("\n11. averagingInt");
        Check.check(3.5, averageLength(List.of("tea", "milk")));
    }
}
