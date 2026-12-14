package streams.Level2SortAndLimit;

import java.util.List;

import streams.common.Check;

/*
 * Remove the duplicates and return the numbers from smallest to largest.
 *
 * Example: [5, 2, 5, 1] -> [1, 2, 5]
 */
public class Q05UniqueSorted {

    static List<Integer> uniqueSorted(List<Integer> numbers) {
        // TODO: write logic using streams
        List<Integer> uniqueSorted = numbers.stream()
                                            .distinct()
                                            .sorted()
                                            .toList();
        return uniqueSorted;
    }

    public static void main(String[] args) {
        Check.check(List.of(1, 2, 5, 9), uniqueSorted(List.of(5, 2, 9, 5, 1, 2)));
        Check.check(List.of(-3, 0, 3), uniqueSorted(List.of(3, 0, -3, 3)));
    }
}
