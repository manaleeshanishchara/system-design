package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Return every prime number from 2 up to the limit.
 *
 * Example: 10 -> [2, 3, 5, 7]
 */
public class Q33PrimeNumbers {

    static List<Integer> primesUpTo(int limit) {
        // TODO: write logic using streams
        return IntStream.rangeClosed(2, limit)
                .filter(n -> IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(i -> n % i == 0))
                .boxed()
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Check.check(List.of(2, 3, 5, 7), primesUpTo(10));
        Check.check(List.of(2, 3, 5, 7, 11, 13, 17, 19, 23), primesUpTo(25));
        Check.check(List.of(), primesUpTo(1));
    }
}
