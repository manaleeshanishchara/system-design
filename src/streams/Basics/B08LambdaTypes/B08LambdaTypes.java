package streams.Basics.B08LambdaTypes;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * A lambda is a small function you can store in a variable. These five types
 * describe what goes in and what comes out.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B08LambdaTypes {

    // 1. Function
    // Make a Function<String, Integer> that gives the length of a word. Call it
    // with apply. This is the type map() needs.
    // "java" -> 4
    //
    // Answer:
    // Function<String, Integer> length = text -> text.length();
    // return length.apply(word);
    static int lengthOf(String word) {
        // TODO: write your code
        Function<String, Integer> length = text -> text.length();
        return length.apply(word);
    }

    // 2. Predicate
    // Make a Predicate<Integer> that checks if a number is even. Call it with
    // test. This is the type filter() needs.
    // 4 -> true
    //
    // Answer:
    // Predicate<Integer> even = n -> n % 2 == 0;
    // return even.test(number);
    static boolean isEven(int number) {
        // TODO: write your code
        Predicate<Integer> even = n -> n % 2 == 0;
        return even.test(number);
    }

    // 3. Consumer
    // Make a Consumer<String> that prints "Hi" and the name. Call it with accept.
    // This is the type forEach() needs.
    //
    // Answer:
    // Consumer<String> hello = person -> System.out.println("Hi " + person);
    // hello.accept(name);
    static void greet(String name) {
        Consumer<String> hello = person -> System.out.println("Hi" + person);
        // TODO: write your code
    }

    // 4. Supplier
    // Make a Supplier<String> that gives "Guest". Call it with get. This is the
    // type orElseGet() needs.
    //
    // Answer:
    // Supplier<String> guest = () -> "Guest";
    // return guest.get();
    static String defaultName() {
        // TODO: write your code
        Supplier<String> guest = () -> "Guest";
        return guest.get();
    }

    // 5. BiFunction
    // Make a BiFunction<Integer, Integer, Integer> that adds two numbers. Call it
    // with apply.
    // 2, 3 -> 5
    //
    // Answer:
    // BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
    // return sum.apply(first, second);
    static int add(int first, int second) {
        // TODO: write your code
        BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("\n1. Function");
        Check.check(4, lengthOf("java"));

        System.out.println("\n2. Predicate");
        Check.check(List.of(true, false), List.of(isEven(4), isEven(7)));

        System.out.println("\n3. Consumer");
        System.out.println("should print: Hi Asha");
        greet("Asha");

        System.out.println("\n4. Supplier");
        Check.check("Guest", defaultName());

        System.out.println("\n5. BiFunction");
        Check.check(5, add(2, 3));
    }
}
