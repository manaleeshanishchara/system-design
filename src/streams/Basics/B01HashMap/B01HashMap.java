package streams.Basics.B01HashMap;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * HashMap stores key -> value pairs. Finding a key is very fast: O(1) on
 * average. It does not remember the order you added things.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B01HashMap {

    // 1. put
    // Save the quantity of the fruit, then return the map. If the fruit is
    // already there, the new quantity replaces the old one.
    // {apple=5}, apple, 8 -> {apple=8}
    //
    // Answer:
    // stock.put(fruit, quantity);
    // return stock;
    static Map<String, Integer> saveQuantity(Map<String, Integer> stock, String fruit, int quantity) {
        // TODO: write your code
        return null;
    }

    // 2. get
    // Return the quantity of the fruit, or null if it is not in the map.
    // {apple=8}, apple -> 8
    //
    // Answer:
    // return stock.get(fruit);
    static Integer findQuantity(Map<String, Integer> stock, String fruit) {
        // TODO: write your code
        return null;
    }

    // 3. getOrDefault
    // Return the quantity of the fruit, or 0 if it is not in the map.
    // {apple=8}, kiwi -> 0
    //
    // Answer:
    // return stock.getOrDefault(fruit, 0);
    static int quantityOrZero(Map<String, Integer> stock, String fruit) {
        // TODO: write your code
        return 0;
    }

    // 4. containsKey
    // Is the fruit in the map?
    // {apple=8}, apple -> true
    //
    // Answer:
    // return stock.containsKey(fruit);
    static boolean hasFruit(Map<String, Integer> stock, String fruit) {
        // TODO: write your code
        return false;
    }

    // 5. remove
    // Delete the fruit, then return the map.
    // {apple=8, banana=2}, banana -> {apple=8}
    //
    // Answer:
    // stock.remove(fruit);
    // return stock;
    static Map<String, Integer> removeFruit(Map<String, Integer> stock, String fruit) {
        // TODO: write your code
        return null;
    }

    // 6. putIfAbsent
    // Add the fruit only if it is not there yet, then return the map. Do not
    // change a fruit that is already there.
    // {apple=8}, apple, 100 -> {apple=8}
    //
    // Answer:
    // stock.putIfAbsent(fruit, quantity);
    // return stock;
    static Map<String, Integer> addIfNew(Map<String, Integer> stock, String fruit, int quantity) {
        // TODO: write your code
        stock.putIfAbsent(fruit, quantity);
        return stock;
    }

    // 7. merge
    // Count how many times each word appears.
    // [tea, milk, tea] -> {milk=1, tea=2}
    //
    // Answer:
    // Map<String, Integer> counts = new HashMap<>();
    // for (String word : words) {
    //     counts.merge(word, 1, Integer::sum);
    // }
    // return counts;
    static Map<String, Integer> countWords(List<String> words) {
        // TODO: write your code
        Map<String, Integer> counts = new HashMap<>();
        for(String word : words){
            counts.merge(word, 1, Integer::sum);
        }
        return counts;
    }

    // 8. computeIfAbsent
    // Group the names by their first letter. Make a new list the first time you
    // see a letter.
    // [Asha, Amit, Ravi] -> {A=[Asha, Amit], R=[Ravi]}
    //
    // Answer:
    // Map<Character, List<String>> groups = new HashMap<>();
    // for (String name : names) {
    //     groups.computeIfAbsent(name.charAt(0), letter -> new ArrayList<>()).add(name);
    // }
    // return groups;
    static Map<Character, List<String>> groupByFirstLetter(List<String> names) {
        // TODO: write your code
        Map<Character, List<String>> groups = new HashMap<>();
        for(String name : names){
            groups.computeIfAbsent(name.charAt(0), letter -> new ArrayList<>()).add(name);
        }
        return groups;
    }

    // 9. computeIfPresent
    // Reduce the quantity of the fruit by 1, then return the map. Do nothing if
    // the fruit is not in the map.
    // {apple=8}, apple -> {apple=7}
    //
    // Answer:
    // stock.computeIfPresent(fruit, (key, quantity) -> quantity - 1);
    // return stock;
    static Map<String, Integer> sellOne(Map<String, Integer> stock, String fruit) {
        // TODO: write your code
        stock.computeIfPresent(fruit, (key, quantity) -> quantity - 1);
        return null;
    }

    // 10. keySet
    // Return only the fruit names.
    // {apple=8, banana=2} -> [apple, banana]
    //
    // Answer:
    // return stock.keySet();
    static Set<String> allFruits(Map<String, Integer> stock) {
        // TODO: write your code
        return stock.keySet();
    }

    // 11. values
    // Add up all the quantities.
    // {apple=8, banana=2} -> 10
    //
    // Answer:
    // int total = 0;
    // for (int quantity : stock.values()) {
    //     total += quantity;
    // }
    // return total;
    static int totalQuantity(Map<String, Integer> stock) {
        // TODO: write your code
        return stock.values().stream().mapToInt(Integer::intValue).sum();
    }

    // 12. entrySet
    // Return the fruits that have a quantity above the limit. Loop over the keys
    // and values together.
    // {apple=8, banana=2}, 5 -> [apple]
    //
    // Answer:
    // List<String> result = new ArrayList<>();
    // for (Map.Entry<String, Integer> entry : stock.entrySet()) {
    //     if (entry.getValue() > limit) {
    //         result.add(entry.getKey());
    //     }
    // }
    // return result;
    static List<String> fruitsWithMoreThan(Map<String, Integer> stock, int limit) {
        // TODO: write your code
        return stock.entrySet().stream()
                .filter(entry -> entry.getValue() > limit)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // 13. forEach
    // Print every fruit and its quantity, like "apple x 8".
    //
    // Answer:
    // stock.forEach((fruit, quantity) -> System.out.println(fruit + " x " + quantity));
    static void printStock(Map<String, Integer> stock) {
        stock.forEach((fruit, quantity) -> System.out.println(fruit + " x " + quantity ));
        // TODO: write your code
    }

    public static void main(String[] args) {
        System.out.println("\n1. put");
        Check.check(Map.of("apple", 8), saveQuantity(new HashMap<>(Map.of("apple", 5)), "apple", 8));
        Check.check(Map.of("apple", 5, "mango", 4), saveQuantity(new HashMap<>(Map.of("apple", 5)), "mango", 4));

        System.out.println("\n2. get");
        Check.check(Arrays.asList(8, null),
                Arrays.asList(findQuantity(Map.of("apple", 8), "apple"), findQuantity(Map.of("apple", 8), "kiwi")));

        System.out.println("\n3. getOrDefault");
        Check.check(List.of(8, 0),
                List.of(quantityOrZero(Map.of("apple", 8), "apple"), quantityOrZero(Map.of("apple", 8), "kiwi")));

        System.out.println("\n4. containsKey");
        Check.check(List.of(true, false),
                List.of(hasFruit(Map.of("apple", 8), "apple"), hasFruit(Map.of("apple", 8), "kiwi")));

        System.out.println("\n5. remove");
        Check.check(Map.of("apple", 8), removeFruit(new HashMap<>(Map.of("apple", 8, "banana", 2)), "banana"));

        System.out.println("\n6. putIfAbsent");
        Check.check(Map.of("apple", 8), addIfNew(new HashMap<>(Map.of("apple", 8)), "apple", 100));
        Check.check(Map.of("apple", 8, "mango", 4), addIfNew(new HashMap<>(Map.of("apple", 8)), "mango", 4));

        System.out.println("\n7. merge");
        Check.check(Map.of("tea", 2, "milk", 1), countWords(List.of("tea", "milk", "tea")));

        System.out.println("\n8. computeIfAbsent");
        Check.check(Map.of('A', List.of("Asha", "Amit"), 'R', List.of("Ravi")),
                groupByFirstLetter(List.of("Asha", "Amit", "Ravi")));

        System.out.println("\n9. computeIfPresent");
        Check.check(Map.of("apple", 7), sellOne(new HashMap<>(Map.of("apple", 8)), "apple"));
        Check.check(Map.of("apple", 8), sellOne(new HashMap<>(Map.of("apple", 8)), "kiwi"));

        System.out.println("\n10. keySet");
        Check.check(Set.of("apple", "banana"), allFruits(Map.of("apple", 8, "banana", 2)));

        System.out.println("\n11. values");
        Check.check(10, totalQuantity(Map.of("apple", 8, "banana", 2)));

        System.out.println("\n12. entrySet");
        Check.check(List.of("apple"), fruitsWithMoreThan(Map.of("apple", 8, "banana", 2), 5));

        System.out.println("\n13. forEach");
        System.out.println("should print: apple x 8");
        printStock(Map.of("apple", 8));
    }
}
