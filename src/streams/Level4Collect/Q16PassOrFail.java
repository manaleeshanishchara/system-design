package streams.Level4Collect;

import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Split the marks into two groups: true = passed (40 or more), false = failed.
 *
 * Example: [90, 39, 40] -> {false=[39], true=[90, 40]}
 */
public class Q16PassOrFail {

    static Map<Boolean, List<Integer>> passOrFail(List<Integer> marks) {
        // TODO: write logic using streams
        Map<Boolean, List<Integer>> passOrFail = marks.stream()
                            .collect(
                                Collectors.partitioningBy(
                                    n -> n >= 40
                                )
                            );
        return passOrFail;
    }

    public static void main(String[] args) {
        Check.check(Map.of(true, List.of(90, 40), false, List.of(39, 12)), passOrFail(List.of(90, 39, 40, 12)));
        Check.check(Map.of(true, List.of(75), false, List.of()), passOrFail(List.of(75)));
    }
}
