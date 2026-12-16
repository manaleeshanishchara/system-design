package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Find the smallest and largest number while going through the list only once.
 * Return an empty list for an empty input.
 *
 * Example: [5, 2, 9] -> [2, 9]
 */
public class Q32MinAndMax {

    static List<Integer> minAndMax(List<Integer> numbers) {
        // TODO: write logic using streams
        return numbers.stream()
                .collect(
                    Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> {
                            if(list.isEmpty()){
                                return List.of();
                            }

                            return List.of(
                                list.stream().min(Comparator.naturalOrder()).get(),
                                list.stream().max(Comparator.naturalOrder()).get()
                            );
                        }
                    )
                );
    }

    public static void main(String[] args) {
        Check.check(List.of(2, 9), minAndMax(List.of(5, 2, 9)));
        Check.check(List.of(7, 7), minAndMax(List.of(7)));
        Check.check(List.of(), minAndMax(List.of()));
    }
}
