package streams.Basics.B13NumberStreams;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * IntStream is a stream of plain int values. It has number methods, like sum
 * and average, that a normal Stream does not have. LongStream and DoubleStream
 * work the same way.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B13NumberStreams {

    // 1. range and boxed
    // Return the numbers from start to end, without the end. boxed() turns an
    // IntStream into a Stream<Integer>, so you can use toList.
    // 1, 5 -> [1, 2, 3, 4]
    //
    // Answer:
    // return IntStream.range(start, end).boxed().toList();
    static List<Integer> numbersBefore(int start, int end) {
        // TODO: write your code
        return IntStream.range(start, end).boxed().toList();
    }

    // 2. rangeClosed
    // Return the numbers from start to end, with the end.
    // 1, 5 -> [1, 2, 3, 4, 5]
    //
    // Answer:
    // return IntStream.rangeClosed(start, end).boxed().toList();
    static List<Integer> numbersUpTo(int start, int end) {
        // TODO: write your code
        return IntStream.rangeClosed(start, end).boxed().toList();
    }

    // 3. mapToObj
    // Make labels from 1 up to count.
    // 3 -> [Item 1, Item 2, Item 3]
    //
    // Answer:
    // return IntStream.rangeClosed(1, count).mapToObj(i -> "Item " + i).toList();
    static List<String> makeLabels(int count) {
        // TODO: write your code
        return IntStream.rangeClosed(1, count).mapToObj(i -> "Item"+i).toList();
    }

    // 4. mapToInt and sum
    // Add up all the marks. Turn the stream into an IntStream first.
    // [40, 90, 80] -> 210
    //
    // Answer:
    // return marks.stream().mapToInt(m -> m).sum();
    static int totalMarks(List<Integer> marks) {
        // TODO: write your code
        return marks.stream().mapToInt(m -> m).sum();
    }

    // 5. average
    // Find the average. Return 0 for an empty list.
    // [40, 90, 80] -> 70.0
    //
    // Answer:
    // return marks.stream().mapToInt(m -> m).average().orElse(0);
    static double averageMarks(List<Integer> marks) {
        // TODO: write your code
        return marks.stream().mapToInt(m->m).average().orElse(0);
    }

    // 6. summaryStatistics
    // Find the lowest and highest marks with only one stream.
    // [40, 90, 80] -> "40 to 90"
    //
    // Answer:
    // IntSummaryStatistics stats = marks.stream().mapToInt(m -> m).summaryStatistics();
    // return stats.getMin() + " to " + stats.getMax();
    static String lowestToHighest(List<Integer> marks) {
        // TODO: write your code
        IntSummaryStatistics stats = marks.stream().mapToInt(m->m).summaryStatistics();
        return stats.getMin() + " to "+stats.getMax();
    }

    public static void main(String[] args) {
        System.out.println("\n1. range and boxed");
        Check.check(List.of(1, 2, 3, 4), numbersBefore(1, 5));

        System.out.println("\n2. rangeClosed");
        Check.check(List.of(1, 2, 3, 4, 5), numbersUpTo(1, 5));

        System.out.println("\n3. mapToObj");
        Check.check(List.of("Item 1", "Item 2", "Item 3"), makeLabels(3));

        System.out.println("\n4. mapToInt and sum");
        Check.check(210, totalMarks(List.of(40, 90, 80)));

        System.out.println("\n5. average");
        Check.check(70.0, averageMarks(List.of(40, 90, 80)));

        System.out.println("\n6. summaryStatistics");
        Check.check("40 to 90", lowestToHighest(List.of(40, 90, 80)));
    }
}
