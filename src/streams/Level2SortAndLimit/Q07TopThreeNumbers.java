package streams.Level2SortAndLimit;

import java.util.Comparator;
import java.util.List;

import streams.common.Check;

/*
 * Return the 3 largest different numbers, largest first. If there are fewer
 * than 3, return all of them.
 *
 * Example: [4, 9, 9, 1, 7] -> [9, 7, 4]
 */
public class Q07TopThreeNumbers {

    static List<Integer> topThree(List<Integer> numbers) {
        // TODO: write logic using streams
        List<Integer> topThree = numbers.stream()
                                        .distinct()
                                        .sorted(Comparator.reverseOrder())
                                        .limit(3)
                                        .toList();
        return topThree;
    }

    public static void main(String[] args) {
        Check.check(List.of(9, 7, 4), topThree(List.of(4, 9, 9, 1, 7)));
        Check.check(List.of(2, 1), topThree(List.of(1, 2, 2)));
        Check.check(List.of(), topThree(List.of()));
    }
}
