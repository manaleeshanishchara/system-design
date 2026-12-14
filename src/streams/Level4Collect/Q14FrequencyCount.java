package streams.Level4Collect;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Count how many times each number appears. This is your EasyDSA
 * FrequencyCount problem, now with streams.
 *
 * Example: [1, 2, 2] -> {1=1, 2=2}
 */
public class Q14FrequencyCount {

    static Map<Integer, Long> countFrequency(List<Integer> numbers) {
        // TODO: write logic using streams
        Map<Integer, Long> freq = numbers.stream()
                                         .collect(Collectors.groupingBy(Function.identity(), HashMap::new, Collectors.counting()));
        
        return freq;
    }

    public static void main(String[] args) {
        Check.check(Map.of(1, 2L, 2, 3L, 3, 1L, 4, 1L), countFrequency(List.of(1, 2, 2, 3, 1, 4, 2)));
        Check.check(Map.of(), countFrequency(List.of()));
    }
}
