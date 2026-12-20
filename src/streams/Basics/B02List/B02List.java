package streams.Basics.B02List;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * List keeps items in order and allows repeats. Positions start at 0.
 * List.of(...) cannot be changed, so wrap it in new ArrayList<>(...) first.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B02List {

    // 1. add
    // Put the name at the end of the list, then return the list.
    // [Ravi], Asha -> [Ravi, Asha]
    //
    // Answer:
    // names.add(name);
    // return names;
    static List<String> addName(List<String> names, String name) {
        // TODO: write your code
        names.add(name);
        return names;
    }

    // 2. add at a position
    // Put the name at the start of the list, then return the list.
    // [Ravi], Asha -> [Asha, Ravi]
    //
    // Answer:
    // names.add(0, name);
    // return names;
    static List<String> addFirstName(List<String> names, String name) {
        // TODO: write your code
        names.add(0, name);
        return names;
    }

    // 3. get
    // Return the last name in the list.
    // [Meena, Ravi, Asha] -> Asha
    //
    // Answer:
    // return names.get(names.size() - 1);
    static String lastName(List<String> names) {
        // TODO: write your code
        return names.get(names.size() - 1);
    }

    // 4. set
    // Replace the name at the position, then return the list.
    // [Meena, Ravi], 1, Diya -> [Meena, Diya]
    //
    // Answer:
    // names.set(position, name);
    // return names;
    static List<String> replaceName(List<String> names, int position, String name) {
        // TODO: write your code
        names.set(position, name);
        return names;
    }

    // 5. remove by position
    // Delete the number at the position, then return the list.
    // [5, 6, 7], 1 -> [5, 7]
    //
    // Answer:
    // numbers.remove(position);
    // return numbers;
    static List<Integer> removeAt(List<Integer> numbers, int position) {
        // TODO: write your code
        numbers.remove(position);
        return numbers;
    }

    // 6. remove by value
    // Delete the number itself, not the position, then return the list. Careful:
    // remove(1) with an int deletes the item at position 1.
    // [3, 2, 1], 1 -> [3, 2]
    //
    // Answer:
    // numbers.remove(Integer.valueOf(number));
    // return numbers;
    static List<Integer> removeNumber(List<Integer> numbers, int number) {
        // TODO: write your code
        numbers.remove(Integer.valueOf(number));
        return numbers;
    }

    // 7. contains
    // Is the name in the list?
    // [Meena, Ravi], Ravi -> true
    //
    // Answer:
    // return names.contains(name);
    static boolean hasName(List<String> names, String name) {
        // TODO: write your code
        return names.contains(name);
    }

    // 8. indexOf
    // Return the first position of the name, or -1 if it is missing.
    // [Ravi, Asha, Diya], Asha -> 1
    //
    // Answer:
    // return names.indexOf(name);
    static int positionOf(List<String> names, String name) {
        // TODO: write your code
        return names.indexOf(name);
    }

    // 9. removeIf
    // Delete every number below the limit, then return the list.
    // [5, 2, 8, 1], 3 -> [5, 8]
    //
    // Answer:
    // numbers.removeIf(n -> n < limit);
    // return numbers;
    static List<Integer> removeSmall(List<Integer> numbers, int limit) {
        // TODO: write your code
        numbers.removeIf(n -> n < limit);
        return numbers;
    }

    // 10. replaceAll
    // Double every number in the list, then return the list.
    // [5, 8] -> [10, 16]
    //
    // Answer:
    // numbers.replaceAll(n -> n * 2);
    // return numbers;
    static List<Integer> doubleAll(List<Integer> numbers) {
        // TODO: write your code
        numbers.replaceAll(n -> n * 2);
        return numbers;
    }

    // 11. sort
    // Sort the list from smallest to largest, then return the list.
    // [5, 8, 6] -> [5, 6, 8]
    //
    // Answer:
    // numbers.sort(Comparator.naturalOrder());
    // return numbers;
    static List<Integer> sortNumbers(List<Integer> numbers) {
        // TODO: write your code
        numbers.sort(Comparator.naturalOrder());
        return numbers;
    }

    // 12. subList
    // Return only the first few items. In subList, the end position is not
    // included.
    // [a, b, c, d], 2 -> [a, b]
    //
    // Answer:
    // return items.subList(0, count);
    static List<String> firstItems(List<String> items, int count) {
        // TODO: write your code
        return items.subList(0, count);
    }

    // 13. for-each loop
    // Add up all the numbers with a for-each loop.
    // [5, 8, 6] -> 19
    //
    // Answer:
    // int sum = 0;
    // for (int number : numbers) {
    //     sum += number;
    // }
    // return sum;
    static int sumWithLoop(List<Integer> numbers) {
        // TODO: write your code
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

    // 14. forEach
    // Print "Hi" and the name for every name. Use the forEach method with a
    // lambda.
    //
    // Answer:
    // names.forEach(name -> System.out.println("Hi " + name));
    static void greetAll(List<String> names) {
        // TODO: write your code
        names.forEach(name -> System.out.println("Hi " + name));
    }

    public static void main(String[] args) {
        System.out.println("\n1. add");
        Check.check(List.of("Ravi", "Asha"), addName(new ArrayList<>(List.of("Ravi")), "Asha"));

        System.out.println("\n2. add at a position");
        Check.check(List.of("Asha", "Ravi"), addFirstName(new ArrayList<>(List.of("Ravi")), "Asha"));

        System.out.println("\n3. get");
        Check.check("Asha", lastName(List.of("Meena", "Ravi", "Asha")));

        System.out.println("\n4. set");
        Check.check(List.of("Meena", "Diya"), replaceName(new ArrayList<>(List.of("Meena", "Ravi")), 1, "Diya"));

        System.out.println("\n5. remove by position");
        Check.check(List.of(5, 7), removeAt(new ArrayList<>(List.of(5, 6, 7)), 1));

        System.out.println("\n6. remove by value");
        Check.check(List.of(3, 2), removeNumber(new ArrayList<>(List.of(3, 2, 1)), 1));

        System.out.println("\n7. contains");
        Check.check(List.of(true, false),
                List.of(hasName(List.of("Meena", "Ravi"), "Ravi"), hasName(List.of("Meena", "Ravi"), "Zoya")));

        System.out.println("\n8. indexOf");
        Check.check(1, positionOf(List.of("Ravi", "Asha", "Diya"), "Asha"));
        Check.check(-1, positionOf(List.of("Ravi", "Asha", "Diya"), "Zoya"));

        System.out.println("\n9. removeIf");
        Check.check(List.of(5, 8), removeSmall(new ArrayList<>(List.of(5, 2, 8, 1)), 3));

        System.out.println("\n10. replaceAll");
        Check.check(List.of(10, 16), doubleAll(new ArrayList<>(List.of(5, 8))));

        System.out.println("\n11. sort");
        Check.check(List.of(5, 6, 8), sortNumbers(new ArrayList<>(List.of(5, 8, 6))));

        System.out.println("\n12. subList");
        Check.check(List.of("a", "b"), firstItems(List.of("a", "b", "c", "d"), 2));

        System.out.println("\n13. for-each loop");
        Check.check(19, sumWithLoop(List.of(5, 8, 6)));

        System.out.println("\n14. forEach");
        System.out.println("should print: Hi Asha, then Hi Ravi");
        greetAll(List.of("Asha", "Ravi"));
    }
}
