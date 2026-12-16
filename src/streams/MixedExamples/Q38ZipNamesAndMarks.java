package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Join two lists position by position. If one list is longer, ignore its extra
 * items.
 *
 * Example: [Asha, Ravi] and [90, 75] -> [Asha=90, Ravi=75]
 */
public class Q38ZipNamesAndMarks {

    static List<String> zip(List<String> names, List<Integer> marks) {
        // TODO: write logic using streams
        return IntStream.range(0, Math.min(names.size(), marks.size()))
                .mapToObj(i -> names.get(i) + "=" + marks.get(i))
                .toList();
    }

    public static void main(String[] args) {
        Check.check(List.of("Asha=90", "Ravi=75"), zip(List.of("Asha", "Ravi"), List.of(90, 75)));
        Check.check(List.of("Asha=90"), zip(List.of("Asha", "Ravi"), List.of(90)));
    }
}
