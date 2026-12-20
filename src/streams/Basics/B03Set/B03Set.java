package streams.Basics.B03Set;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * Set keeps only different items, no repeats. Checking if something is inside
 * a HashSet is very fast: O(1) on average.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B03Set {

    // 1. add
    // Add the skill. Return true if it was new, or false if it was already there.
    // [Java], SQL -> true
    //
    // Answer:
    // return skills.add(skill);
    static boolean isNewSkill(Set<String> skills, String skill) {
        // TODO: write your code
        return skills.add(skill);
    }

    // 2. contains
    // Is the skill in the set?
    // [Java, SQL], Java -> true
    //
    // Answer:
    // return skills.contains(skill);
    static boolean hasSkill(Set<String> skills, String skill) {
        // TODO: write your code
        return false;
    }

    // 3. remove
    // Delete the skill, then return the set.
    // [Java, SQL], SQL -> [Java]
    //
    // Answer:
    // skills.remove(skill);
    // return skills;
    static Set<String> removeSkill(Set<String> skills, String skill) {
        // TODO: write your code
        skills.remove(skill);
        return skills;
    }

    // 4. addAll
    // Return everything from both sets. Copy the first set, so you do not change
    // it.
    // [1, 2, 3], [2, 3, 4] -> [1, 2, 3, 4]
    //
    // Answer:
    // Set<Integer> result = new HashSet<>(first);
    // result.addAll(second);
    // return result;
    static Set<Integer> inEither(Set<Integer> first, Set<Integer> second) {
        // TODO: write your code
        Set<Integer> result = new HashSet<>(first);
        result.addAll(second);
        return result;
    }

    // 5. retainAll
    // Return only the numbers that are in both sets. Copy the first set, so you
    // do not change it.
    // [1, 2, 3], [2, 3, 4] -> [2, 3]
    //
    // Answer:
    // Set<Integer> result = new HashSet<>(first);
    // result.retainAll(second);
    // return result;
    static Set<Integer> inBoth(Set<Integer> first, Set<Integer> second) {
        // TODO: write your code
        Set<Integer> result = new HashSet<>(first);
        result.retainAll(second);
        return result;
    }

    // 6. removeAll
    // Return the numbers that are in the first set but not in the second. Copy
    // the first set, so you do not change it.
    // [1, 2, 3], [2, 3, 4] -> [1]
    //
    // Answer:
    // Set<Integer> result = new HashSet<>(first);
    // result.removeAll(second);
    // return result;
    static Set<Integer> onlyInFirst(Set<Integer> first, Set<Integer> second) {
        // TODO: write your code
        Set<Integer> result = new HashSet<>(first);
        result.removeAll(second);

        return result;
    }

    // 7. forEach
    // Print every skill on its own line.
    //
    // Answer:
    // skills.forEach(skill -> System.out.println(skill));
    static void printSkills(Set<String> skills) {
        // TODO: write your code
        skills.forEach(skill -> System.out.println(skill));
    }

    public static void main(String[] args) {
        System.out.println("\n1. add");
        Check.check(List.of(true, false),
                List.of(isNewSkill(new HashSet<>(Set.of("Java")), "SQL"),
                        isNewSkill(new HashSet<>(Set.of("Java")), "Java")));

        System.out.println("\n2. contains");
        Check.check(List.of(true, false),
                List.of(hasSkill(Set.of("Java", "SQL"), "Java"), hasSkill(Set.of("Java", "SQL"), "Go")));

        System.out.println("\n3. remove");
        Check.check(Set.of("Java"), removeSkill(new HashSet<>(Set.of("Java", "SQL")), "SQL"));

        System.out.println("\n4. addAll");
        Check.check(Set.of(1, 2, 3, 4), inEither(Set.of(1, 2, 3), Set.of(2, 3, 4)));

        System.out.println("\n5. retainAll");
        Check.check(Set.of(2, 3), inBoth(Set.of(1, 2, 3), Set.of(2, 3, 4)));

        System.out.println("\n6. removeAll");
        Check.check(Set.of(1), onlyInFirst(Set.of(1, 2, 3), Set.of(2, 3, 4)));

        System.out.println("\n7. forEach");
        System.out.println("should print: Java, then SQL");
        printSkills(new LinkedHashSet<>(List.of("Java", "SQL"))); // LinkedHashSet keeps the order
    }
}
