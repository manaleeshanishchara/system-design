package streams.MixedExamples;

import java.util.stream.LongStream;

import streams.common.Check;

/*
 * Return the factorial of n, without a loop. The factorial of 0 is 1.
 * Works up to n = 20; after that the answer is too big for a long.
 *
 * Example: 5 -> 120
 */
public class Q23Factorial {

    static long factorial(int n) {
        // TODO: write logic using streams
        return LongStream.rangeClosed(1,n)
                .reduce(1, (a,b) -> a*b);
    }

    public static void main(String[] args) {
        Check.check(120L, factorial(5));
        Check.check(1L, factorial(0));
        Check.check(2432902008176640000L, factorial(20));
    }
}
