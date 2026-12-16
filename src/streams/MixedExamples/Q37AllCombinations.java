package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Pair every size with every colour, like the options on a shopping site.
 *
 * Example: [S, M] and [Red, Blue] -> [S-Red, S-Blue, M-Red, M-Blue]
 */
public class Q37AllCombinations {

    static List<String> combinations(List<String> sizes, List<String> colours) {
        // TODO: write logic using streams
        return sizes.stream()
                .flatMap(size -> colours.stream().map(colour -> size + "-" + colour))
                .toList();
    }

    public static void main(String[] args) {
        Check.check(List.of("S-Red", "S-Blue", "M-Red", "M-Blue"),
                combinations(List.of("S", "M"), List.of("Red", "Blue")));
        Check.check(List.of(), combinations(List.of("S", "M"), List.of()));
    }
}
