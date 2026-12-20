package streams.Basics.B06Arrays;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * Arrays (with an s) is a helper class with ready-made methods for arrays.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B06Arrays {

    // 1. toString
    // Turn the array into readable text.
    // { 5, 2, 9 } -> "[5, 2, 9]"
    //
    // Answer:
    // return Arrays.toString(numbers);
    static String toText(int[] numbers) {
        // TODO: write your code
        return Arrays.toString(numbers);
    }

    // 2. sort
    // Sort the array from smallest to largest, then return it.
    // [5, 2, 9, 1] -> [1, 2, 5, 9]
    //
    // Answer:
    // Arrays.sort(numbers);
    // return numbers;
    static int[] sortNumbers(int[] numbers) {
        // TODO: write your code
        Arrays.sort(numbers);
        return numbers;
    }

    // 3. fill
    // Make an array of the given length with the same value in every place.
    // 3, -1 -> [-1, -1, -1]
    //
    // Answer:
    // int[] result = new int[length];
    // Arrays.fill(result, value);
    // return result;
    static int[] filledArray(int length, int value) {
        // TODO: write your code
        int[] result = new int[length];
        Arrays.fill(result, value);
        return null;
    }

    // 4. copyOf
    // Copy the array into a new one with the given length. Extra places become 0.
    // [1, 2, 5], 2 -> [1, 2]
    //
    // Answer:
    // return Arrays.copyOf(numbers, length);
    static int[] copyWithLength(int[] numbers, int length) {
        // TODO: write your code
        return Arrays.copyOf(numbers, length);
    }

    // 5. copyOfRange
    // Copy a part of the array. The start is included, the end is not.
    // [1, 2, 5, 9], 1, 3 -> [2, 5]
    //
    // Answer:
    // return Arrays.copyOfRange(numbers, start, end);
    static int[] copyPart(int[] numbers, int start, int end) {
        // TODO: write your code
        return Arrays.copyOfRange(numbers, start, end);
    }

    // 6. asList
    // Turn the array into a List.
    // { "Asha", "Ravi" } -> [Asha, Ravi]
    //
    // Answer:
    // return Arrays.asList(names);
    static List<String> arrayToList(String[] names) {
        // TODO: write your code
        return Arrays.asList(names);
    }

    public static void main(String[] args) {
        System.out.println("\n1. toString");
        Check.check("[5, 2, 9]", toText(new int[] { 5, 2, 9 }));

        System.out.println("\n2. sort");
        Check.check("[1, 2, 5, 9]", Arrays.toString(sortNumbers(new int[] { 5, 2, 9, 1 })));

        System.out.println("\n3. fill");
        Check.check("[-1, -1, -1]", Arrays.toString(filledArray(3, -1)));

        System.out.println("\n4. copyOf");
        Check.check("[1, 2]", Arrays.toString(copyWithLength(new int[] { 1, 2, 5 }, 2)));
        Check.check("[1, 2, 5, 0, 0]", Arrays.toString(copyWithLength(new int[] { 1, 2, 5 }, 5)));

        System.out.println("\n5. copyOfRange");
        Check.check("[2, 5]", Arrays.toString(copyPart(new int[] { 1, 2, 5, 9 }, 1, 3)));

        System.out.println("\n6. asList");
        Check.check(List.of("Asha", "Ravi"), arrayToList(new String[] { "Asha", "Ravi" }));
    }
}
