package streams.Level5Advanced;

import java.util.List;

import streams.common.Check;

/*
 * Turn a list of lists into one single list, keeping the order.
 *
 * Example: [[1, 2], [3], []] -> [1, 2, 3]
 */
public class Q17FlattenLists {

    static List<Integer> flatten(List<List<Integer>> lists) {
        // TODO: write logic using streams
        List<Integer> flattenList = lists.stream()
                                        .flatMap(List::stream)
                                        .toList();
        return flattenList;
    }

    public static void main(String[] args) {
        Check.check(List.of(1, 2, 3, 4), flatten(List.of(List.of(1, 2), List.of(3), List.of(), List.of(4))));
        Check.check(List.of(), flatten(List.of()));
    }
}
