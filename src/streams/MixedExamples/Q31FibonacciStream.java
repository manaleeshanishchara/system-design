package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Return the first n Fibonacci numbers. This is your EasyDSA Fibonacci
 * problem, now with streams.
 *
 * Example: 6 -> [0, 1, 1, 2, 3, 5]
 */
public class Q31FibonacciStream {

    static List<Long> fibonacci(int n) {
        // TODO: write logic using streams
        return Stream.iterate(new long[]{0,1}, f -> new long[]{f[1], f[0] + f[1]})
                .limit(n)
                .map(f -> f[0])
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Check.check(List.of(0L, 1L, 1L, 2L, 3L, 5L), fibonacci(6));
        Check.check(List.of(0L), fibonacci(1));
        Check.check(List.of(), fibonacci(0));
    }
}
